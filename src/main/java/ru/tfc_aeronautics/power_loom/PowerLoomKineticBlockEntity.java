package ru.tfc_aeronautics.power_loom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;

import net.dries007.tfc.client.TFCSounds;
import net.dries007.tfc.common.blockentities.rotation.RotationSinkBlockEntity;
import net.dries007.tfc.common.capabilities.InventoryItemHandler;
import net.dries007.tfc.common.capabilities.PartialItemHandler;
import net.dries007.tfc.common.capabilities.SidedHandler;
import net.dries007.tfc.common.blocks.devices.PowerLoomBlock;
import net.dries007.tfc.common.container.ISlotCallback;
import net.dries007.tfc.common.recipes.LoomRecipe;
import net.dries007.tfc.config.TFCConfig;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.rotation.NetworkAction;
import net.dries007.tfc.util.rotation.Node;
import net.dries007.tfc.util.rotation.Rotation;
import net.dries007.tfc.util.rotation.SinkNode;

/**
 * Create-kinetic block entity for TFC's {@code tfc:power_loom}.
 *
 * <p>Replaces TFC's {@code PowerLoomBlockEntity} (see {@code PowerLoomBlockMixin}) so the loom can
 * live in a Create kinetic network on its usual power port side ({@code FACING.getClockWise()}):
 * rotation is converted to the same radians-per-tick "push" accumulator TFC uses, with a stress
 * impact of 4 SU registered in {@code BlockStressValues}. The original TFC rotation network
 * connection ({@link SinkNode}) is kept as well, so a TFC source can still drive the loom.
 *
 * <p>The weaving state machine, inventory rules and right-click interaction are ported from TFC's
 * {@code LoomBlockEntity} / {@code PowerLoomBlockEntity}. Feed and output are exposed through an
 * {@code IItemHandler} capability so Create funnels (and vanilla hoppers) can load the recipe
 * input and unload the finished product.
 */
public class PowerLoomKineticBlockEntity extends KineticBlockEntity implements RotationSinkBlockEntity, ISlotCallback {

    public static final int SLOT_RECIPE = 0;
    public static final int SLOT_OUTPUT = 1;

    /** Same accumulated-angle threshold as TFC's power loom: one push per quarter turn. */
    private static final float PROGRESS_FOR_ONE_PUSH = Mth.TWO_PI / 4f;
    /** 1 RPM = 1 revolution / 60 s = 2π / (20 * 60) radians per tick. */
    private static final float CREATE_RADIANS_PER_TICK_PER_RPM = Mth.TWO_PI / (20f * 60f);
    /** TFC pushes at most once per second (20 ticks). */
    private static final int PUSH_COOLDOWN_TICKS = 20;

    protected final InventoryItemHandler inventory;
    protected final SidedHandler<IItemHandlerModifiable> sidedInventory;

    @Nullable private LoomRecipe recipe;
    @Nullable private ResourceLocation lastTexture;
    private int progress;
    private long lastPushed;
    private boolean needsProgressUpdate;
    private boolean needsRecipeUpdate;
    private boolean needsClientUpdate;
    private float progressTicker;

    private final SinkNode node;

    public PowerLoomKineticBlockEntity(BlockPos pos, BlockState state) {
        this(PowerLoomKineticRegistration.POWER_LOOM_BE.get(), pos, state);
    }

    public PowerLoomKineticBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);

        this.inventory = new InventoryItemHandler(this, 2);
        this.sidedInventory = new SidedHandler<>(this.inventory);
        if (TFCConfig.SERVER.loomEnableAutomation.get()) {
            // Loading from the sides and the top; unloading from the sides and the bottom.
            this.sidedInventory.on(new PartialItemHandler(inventory).insert(SLOT_RECIPE).extract(SLOT_OUTPUT), Direction.Plane.HORIZONTAL);
            this.sidedInventory.on(new PartialItemHandler(inventory).insert(SLOT_RECIPE), Direction.UP);
            this.sidedInventory.on(new PartialItemHandler(inventory).extract(SLOT_OUTPUT), Direction.DOWN);
        }

        final Direction connection = state.getValue(PowerLoomBlock.FACING).getClockWise();
        this.node = new SinkNode(pos, connection) {
            @Override
            public String toString() {
                return "PowerLoom[pos=%s]".formatted(pos());
            }
        };
    }

    @Nullable
    public IItemHandler getSidedInventory(@Nullable Direction side) {
        return sidedInventory.get(side);
    }

    // --- TFC rotation network (legacy) -------------------------------------

    @Override
    public Node getRotationNode() {
        return node;
    }

    @Override
    public void onLoad() {
        super.onLoad();
        performNetworkAction(NetworkAction.ADD);
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        performNetworkAction(NetworkAction.REMOVE);
    }

    @Override
    public void remove() {
        super.remove();
        performNetworkAction(NetworkAction.REMOVE);
    }

    /**
     * Rotation angle for the renderer: TFC network rotation if present, otherwise the angle implied
     * by the Create speed (1 RPM = 0.3 degrees per tick).
     */
    @Override
    public float getRotationAngle(float partialTick) {
        final Rotation tfcRotation = node.rotation();
        if (tfcRotation != null) {
            return Rotation.angle(tfcRotation, partialTick);
        }
        if (level == null) {
            return 0f;
        }
        final double degrees = (((level.getGameTime() % 12000) + partialTick) * getSpeed() * 0.3d);
        final double wrapped = ((degrees % 360d) + 360d) % 360d;
        return (float) (wrapped / 180d * Math.PI);
    }

    // --- ticking ------------------------------------------------------------

    @Override
    public void tick() {
        super.tick();
        if (level == null) {
            return;
        }

        if (needsRecipeUpdate) {
            updateCachedRecipe();
            needsRecipeUpdate = false;
        }

        if (recipe != null && lastTexture == null) {
            lastTexture = recipe.getInProgressTexture();
        }

        if (level.isClientSide) {
            return;
        }

        weaveTick();

        if (needsClientUpdate) {
            needsClientUpdate = false;
            sendData();
            setChanged();
        }
    }

    private void weaveTick() {
        // 1. Accumulate rotation from both Create kinetic and legacy TFC rotation network.
        float rotationSpeed = 0f;
        final Rotation tfcRotation = node.rotation();
        if (tfcRotation != null) {
            rotationSpeed += Math.abs(tfcRotation.speed());
        }
        final float createSpeed = getSpeed();
        if (createSpeed != 0f) {
            rotationSpeed += Math.abs(createSpeed) * CREATE_RADIANS_PER_TICK_PER_RPM;
        }

        if (rotationSpeed > 0f) {
            progressTicker += rotationSpeed;
            if (progressTicker > PROGRESS_FOR_ONE_PUSH) {
                progressTicker = 0f;
                tryPush();
            }
        }

        // 2. Apply a pending push after the cooldown, like TFC's LoomBlockEntity.
        if (recipe != null && needsProgressUpdate && level.getGameTime() - lastPushed >= PUSH_COOLDOWN_TICKS) {
            needsProgressUpdate = false;
            progress++;
            if (progress == recipe.getStepCount()) {
                inventory.setStackInSlot(SLOT_RECIPE, ItemStack.EMPTY);
                inventory.setStackInSlot(SLOT_OUTPUT, recipe.assemble(inventory.getStackInSlot(SLOT_RECIPE)));
            }
            markForSync();
        }
    }

    private void tryPush() {
        if (recipe != null
            && recipe.getInputCount() == inventory.getStackInSlot(SLOT_RECIPE).getCount()
            && progress < recipe.getStepCount()
            && !needsProgressUpdate) {
            level.playSound(null, worldPosition, TFCSounds.LOOM_WEAVE.get(), SoundSource.BLOCKS, 1f,
                1f + ((level.random.nextFloat() - level.random.nextFloat()) / 16f));
            lastPushed = level.getGameTime();
            needsProgressUpdate = true;
            markForSync();
        }
    }

    // --- interaction --------------------------------------------------------

    public ItemInteractionResult onRightClick(Player player) {
        final ItemStack heldItem = player.getMainHandItem();

        // Shift: take back the input.
        if (player.isShiftKeyDown()) {
            if (!inventory.getStackInSlot(SLOT_RECIPE).isEmpty()) {
                ItemHandlerHelper.giveItemToPlayer(player, inventory.extractItem(SLOT_RECIPE, Integer.MAX_VALUE, false));
                clearRecipe();
                markForSync();
                return ItemInteractionResult.sidedSuccess(level != null && level.isClientSide);
            }
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        // Completed: give the product.
        if (!inventory.getStackInSlot(SLOT_OUTPUT).isEmpty()) {
            ItemHandlerHelper.giveItemToPlayer(player, inventory.getStackInSlot(SLOT_OUTPUT).copy());
            inventory.setStackInSlot(SLOT_OUTPUT, ItemStack.EMPTY);
            markForSync();
            clearRecipe();
            return ItemInteractionResult.sidedSuccess(level != null && level.isClientSide);
        }
        // Empty: start a recipe.
        final ItemStack recipeItem = inventory.getStackInSlot(SLOT_RECIPE);
        if (recipeItem.isEmpty() && isItemValid(SLOT_RECIPE, heldItem)) {
            inventory.setStackInSlot(SLOT_RECIPE, heldItem.split(1));
            updateCachedRecipe();
            markForSync();
            return ItemInteractionResult.sidedSuccess(level != null && level.isClientSide);
        }
        // Add more of the same input.
        if (!recipeItem.isEmpty() && heldItem.getItem() == recipeItem.getItem() && recipe != null && recipe.getInputCount() > recipeItem.getCount()) {
            inventory.getStackInSlot(SLOT_RECIPE).grow(1);
            heldItem.shrink(1);
            markForSync();
            return ItemInteractionResult.sidedSuccess(level != null && level.isClientSide);
        }
        // Power looms cannot be operated manually.
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    // --- inventory rules (ported from TFC's LoomBlockEntity) ---------------

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        if (slot == SLOT_RECIPE) {
            if (!inventory.getStackInSlot(SLOT_OUTPUT).isEmpty()) {
                return false;
            }
            return LoomRecipe.getRecipe(stack) != null;
        }
        return true;
    }

    @Override
    public int getSlotStackLimit(int slot) {
        if (slot == SLOT_OUTPUT) {
            return 64;
        }
        return recipe != null ? recipe.getInputCount() : 1;
    }

    @Override
    public void setAndUpdateSlots(int slot) {
        needsRecipeUpdate = true;
        markForSync();
    }

    private void updateCachedRecipe() {
        recipe = LoomRecipe.getRecipe(inventory.getStackInSlot(SLOT_RECIPE));
        if (recipe == null && progress > 0) {
            progress = 0;
            markForSync();
        }
        if (inventory.getStackInSlot(SLOT_OUTPUT).isEmpty()) {
            lastTexture = null;
            markForSync();
        }
    }

    private void clearRecipe() {
        progress = 0;
        recipe = null;
        lastTexture = null;
        markForSync();
    }

    private void markForSync() {
        needsClientUpdate = true;
    }

    public void ejectInventory() {
        if (level == null) {
            return;
        }
        for (int i = 0; i < inventory.getSlots(); i++) {
            final ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) {
                Block.popResource(level, worldPosition, stack.copy());
                inventory.setStackInSlot(i, ItemStack.EMPTY);
            }
        }
    }

    // --- renderer/tooltip accessors ----------------------------------------

    public int getCount() {
        return inventory.getStackInSlot(SLOT_RECIPE).getCount();
    }

    public int getProgress() {
        return progress;
    }

    @Nullable
    public LoomRecipe getRecipe() {
        return recipe;
    }

    @Nullable
    public ResourceLocation getLastTexture() {
        return lastTexture;
    }

    // --- persistence / sync -------------------------------------------------

    @Override
    protected void write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        tag.putInt("progress", progress);
        if (lastTexture != null) {
            tag.putString("lastTexture", lastTexture.toString());
        }
        tag.putLong("lastPushed", lastPushed);
        tag.put("inventory", inventory.serializeNBT(registries));
        super.write(tag, registries, clientPacket);
    }

    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        progress = tag.getInt("progress");
        lastTexture = tag.contains("lastTexture", Tag.TAG_STRING) ? Helpers.resourceLocation(tag.getString("lastTexture")) : null;
        lastPushed = tag.getLong("lastPushed");
        inventory.deserializeNBT(registries, tag.getCompound("inventory"));
        needsRecipeUpdate = true;
        super.read(tag, registries, clientPacket);
    }
}
