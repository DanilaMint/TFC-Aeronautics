package ru.tfc_aeronautics.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.decoration.bracket.BracketedBlockEntityBehaviour;
import com.simibubi.create.content.equipment.wrench.IWrenchableWithBracket;
import com.simibubi.create.content.kinetics.KineticNetwork;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntityTicker;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;

import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementHelpers;

import net.dries007.tfc.common.blocks.rotation.AbstractShaftAxleBlock;
import net.dries007.tfc.common.blocks.rotation.AxleBlock;

import ru.tfc_aeronautics.axle.WoodenAxleBlockEntity;
import ru.tfc_aeronautics.axle.WoodenAxleEncased;
import ru.tfc_aeronautics.axle.WoodenAxleRegistration;

/**
 * Turns TFC's wooden axle ({@code tfc:wood/axle/<wood>}) into a Create kinetic shaft:
 * it implements {@link IRotate}, spawns our {@link WoodenAxleBlockEntity} (which extends
 * {@code SimpleKineticBlockEntity}) instead of TFC's rotation node entity, and supports
 * Create casings and brackets like {@code create:shaft}.
 */
@Mixin(AxleBlock.class)
public abstract class AxleBlockMixin implements IRotate, IWrenchableWithBracket {

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(AxleBlock.AXIS);
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == state.getValue(AxleBlock.AXIS);
    }

    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WoodenAxleBlockEntity(WoodenAxleRegistration.WOODEN_AXLE_BE.get(), pos, state);
    }

    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (type == (BlockEntityType<?>) WoodenAxleRegistration.WOODEN_AXLE_BE.get()) {
            return new SmartBlockEntityTicker<>();
        }
        return null;
    }

    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (oldState.getBlock() != state.getBlock()) {
            return;
        }
        if (oldState.getValue(AxleBlock.AXIS) != state.getValue(AxleBlock.AXIS)) {
            return;
        }
        if (level.getBlockEntity(pos) instanceof KineticBlockEntity kbe) {
            kbe.preventSpeedUpdate = 2;
        }
    }

    public void updateIndirectNeighbourShapes(BlockState state, LevelAccessor level, BlockPos pos, int flags, int recursionLeft) {
        if (level.isClientSide()) {
            return;
        }
        if (!(level.getBlockEntity(pos) instanceof KineticBlockEntity kbe)) {
            return;
        }
        if (kbe.preventSpeedUpdate > 0) {
            return;
        }
        if (kbe.hasNetwork()) {
            KineticNetwork network = kbe.getOrCreateNetwork();
            if (network != null) {
                network.remove(kbe);
            }
        }
        kbe.detachKinetics();
        kbe.removeSource();
        kbe.clearKineticInformation();
        kbe.updateSpeed = true;
    }

    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (player.isShiftKeyDown() || !player.mayBuild()) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (state.getValue(WoodenAxleEncased.ENCASED) == WoodenAxleEncased.Casing.NONE) {
            WoodenAxleEncased.Casing casing = casingFor(stack);
            if (casing != WoodenAxleEncased.Casing.NONE) {
                if (level.isClientSide) {
                    return ItemInteractionResult.SUCCESS;
                }
                BlockState encasedState = state.setValue(WoodenAxleEncased.ENCASED, casing);
                KineticBlockEntity.switchToBlockState(level, pos, encasedState);
                SoundType soundType = encasedState.getSoundType();
                level.playSound(null, pos, soundType.getPlaceSound(), SoundSource.BLOCKS,
                    (soundType.getVolume() + 1.0F) / 2.0F, soundType.getPitch() * 0.8F);
                if (!player.isCreative()) {
                    stack.shrink(1);
                    if (stack.isEmpty()) {
                        player.setItemInHand(hand, ItemStack.EMPTY);
                    }
                }
                return ItemInteractionResult.SUCCESS;
            }
        }
        IPlacementHelper helper = PlacementHelpers.get(WoodenAxleRegistration.PLACEMENT_HELPER_ID);
        if (helper.matchesItem(stack)) {
            return helper.getOffset(player, level, state, pos, hitResult)
                .placeInWorld(level, (BlockItem) stack.getItem(), player, hand, hitResult);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    private static WoodenAxleEncased.Casing casingFor(ItemStack stack) {
        if (stack.is(AllBlocks.ANDESITE_CASING.asItem())) {
            return WoodenAxleEncased.Casing.ANDESITE;
        }
        if (stack.is(AllBlocks.BRASS_CASING.asItem())) {
            return WoodenAxleEncased.Casing.BRASS;
        }
        return WoodenAxleEncased.Casing.NONE;
    }

    @Override
    public InteractionResult onWrenched(BlockState state, UseOnContext context) {
        if (!(context.getLevel().getBlockEntity(context.getClickedPos()) instanceof KineticBlockEntity)) {
            return InteractionResult.PASS;
        }
        return IWrenchableWithBracket.super.onWrenched(state, context);
    }

    @Override
    public InteractionResult onSneakWrenched(BlockState state, UseOnContext context) {
        if (state.getValue(WoodenAxleEncased.ENCASED) != WoodenAxleEncased.Casing.NONE) {
            Level level = context.getLevel();
            BlockPos pos = context.getClickedPos();
            if (level.isClientSide) {
                return InteractionResult.SUCCESS;
            }
            level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
            KineticBlockEntity.switchToBlockState(level, pos,
                state.setValue(WoodenAxleEncased.ENCASED, WoodenAxleEncased.Casing.NONE));
            return InteractionResult.SUCCESS;
        }
        return IWrenchableWithBracket.super.onSneakWrenched(state, context);
    }

    @Override
    public Optional<ItemStack> removeBracket(BlockGetter world, BlockPos pos, boolean inOnReplacedContext) {
        BracketedBlockEntityBehaviour behaviour = BlockEntityBehaviour.get(world, pos, BracketedBlockEntityBehaviour.TYPE);
        if (behaviour == null) {
            return Optional.empty();
        }
        BlockState bracket = behaviour.removeBracket(inOnReplacedContext);
        if (bracket == null) {
            return Optional.empty();
        }
        return Optional.of(new ItemStack(bracket.getBlock()));
    }

    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        boolean sameBlockStateChange = newState.getBlock() == state.getBlock()
            && newState.getValue(AxleBlock.AXIS) == state.getValue(AxleBlock.AXIS)
            && newState.hasProperty(WoodenAxleEncased.ENCASED);
        if (state != newState && !isMoving && !sameBlockStateChange) {
            removeBracket(level, pos, true).ifPresent(stack -> Block.popResource(level, pos, stack));
        }
    }
}
