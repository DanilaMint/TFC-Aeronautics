package ru.aeronautics.client.ponder.scenes;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import net.createmod.catnip.math.VecHelper;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;

import com.simibubi.create.content.kinetics.press.PressingBehaviour;
import com.simibubi.create.content.logistics.depot.DepotBlockEntity;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;

import net.dries007.tfc.common.component.heat.HeatCapability;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;

import ru.tfc_aeronautics.stamping_press.StampingPressBlockEntity;

/**
 * Ponder scenes for tfc_aeronautics:stamping_press.
 *
 * Scene id: "stamping_press/pressing"
 *   - NBT path:  assets/tfc_aeronautics/ponder/stamping_press/pressing.nbt
 *   - Lang keys: tfc_aeronautics.ponder.stamping_press/pressing.header
 *                tfc_aeronautics.ponder.stamping_press/pressing.text_N
 *
 * Layout (size [5, 5, 5]) — y=0 is the diorite cobble platform; content at y=1..3:
 *
 *   y=0: tfc:rock/cobble/diorite platform (5x5)
 *   (2, 1, 2): create:depot — the press reads its input from press.below(2)
 *   (2, 2, 2): empty — the gap between the depot and the press
 *   (2, 3, 2): tfc_aeronautics:stamping_press (facing=east)
 *
 * The press faces east, so its filter slot sits on the two faces perpendicular
 * to the shaft (north and south). Ponder's camera looks at the scene from the
 * north-west (yaw = yRotation + 180 = 325°), so the northern slot is the one
 * on screen — that is the one the scene points at.
 *
 * Simulation notes:
 *   - The press block entity ticks inside Ponder (Ponder ticks block entities
 *     and marks them virtual, so the client-side "wait for the server packet"
 *     pause in {@link PressingBehaviour#tick()} never triggers and the strike
 *     cycle plays out to the end).
 *   - At 32 RPM {@link PressingBehaviour#getRunningTickSpeed()} returns 4, so
 *     the head reaches the bottom (CYCLE / 2 = 120 ticks) 30 ticks after
 *     {@link PressingBehaviour#start(PressingBehaviour.Mode)} — that is where
 *     the strike effects and the result swap happen.
 *   - The result is swapped in place inside the depot: one copper ingot
 *     (heated above the 648 °C forging temperature) becomes one copper
 *     pickaxe head, exactly like the tfc:anvil recipe
 *     "metal/pickaxe_head/copper" does.
 */
public final class StampingPressScenes {

    /** Copper ingot, heated well above its 648 °C forging temperature. */
    private static final float INGOT_TEMPERATURE = 700f;

    /**
     * The filter slot sits half a voxel outside the press model (the model is an
     * opaque shell, so the value box has to stick out of it) — {@code z=16} is the
     * south face, {@code z=16.5} is the slot itself.
     */
    private static final float FILTER_SLOT_OUTSET = 0.03125f;

    /**
     * A depot renders its held item flat, {@code 15/16} above the block's base —
     * which, with the depot two blocks below the press, is exactly where the item
     * appears to hang under the press.
     */
    private static final float DEPOT_ITEM_HEIGHT = 0.4375f;

    private StampingPressScenes() {}

    public static void pressing(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("stamping_press/pressing", "Stamping TFC parts with the Stamping Press");
        scene.configureBasePlate(0, 0, 5);

        BlockPos pressPos = util.grid().at(2, 3, 2);
        BlockPos depotPos = util.grid().at(2, 1, 2);

        Selection pressSel = util.select().position(pressPos);

        ItemStack ingot = new ItemStack(
            TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.INGOT).get());
        ItemStack pickaxeHead = new ItemStack(
            TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.PICKAXE_HEAD).get());
        HeatCapability.setTemperature(ingot, INGOT_TEMPERATURE);

        Vec3 pressSide = util.vector().blockSurface(pressPos, Direction.NORTH, FILTER_SLOT_OUTSET);
        Vec3 depotCenter = util.vector().centerOf(depotPos);
        Vec3 depotItemPoint = depotCenter.add(0, DEPOT_ITEM_HEIGHT, 0);

        // === Phase A — the stand ============================================

        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.idle(5);
        scene.world().showSection(util.select().layersFrom(1), Direction.DOWN);
        scene.idle(20);

        // === Phase B — the press ============================================

        scene.overlay().showText(100)
            .text("The Stamping Press forges metals on its own, following TFC anvil recipes.")
            .pointAt(util.vector().topOf(pressPos))
            .attachKeyFrame()
            .placeNearTarget();
        scene.idle(120);

        // === Phase C — the filter ===========================================
        // The filter holds the RESULT, not the input: the press looks for a
        // recipe whose output passes the filter.

        scene.overlay().showFilterSlotInput(pressSide, Direction.NORTH, 100);
        scene.overlay().showText(100)
            .text("To choose the result, place it in the press's filter.")
            .pointAt(pressSide)
            .attachKeyFrame()
            .placeNearTarget();
        // The pointer has to be gone before the result shows up in the slot, so
        // that putting it there reads as a step of its own.
        scene.idle(110);

        scene.world().setFilterData(pressSel, StampingPressBlockEntity.class, pickaxeHead);
        playFilterInsertSound(scene);
        scene.idle(60);

        // === Phase D — the input =============================================

        scene.world().modifyBlockEntity(depotPos, DepotBlockEntity.class,
            be -> be.setHeldItem(ingot));
        scene.idle(10);

        scene.overlay().showText(100)
            .text("The input item must be heated to its forging temperature.")
            .pointAt(depotItemPoint)
            .attachKeyFrame()
            .placeNearTarget();
        scene.idle(40);

        // A hot item inside a container has no glow of its own, so the heat is
        // shown with a little steam above the depot.
        RandomSource random = RandomSource.create();
        ParticleOptions steam = ParticleTypes.SMOKE;
        scene.effects().emitParticles(depotCenter.add(0, 0.35, 0),
            scene.effects().simpleParticleEmitter(steam,
                VecHelper.offsetRandomly(new Vec3(0, 0.06, 0), random, 0.05f)),
            1, 1);
        scene.idle(60);

        // === Phase E — power ================================================

        scene.world().setKineticSpeed(pressSel, 32f);
        scene.effects().indicateSuccess(pressPos);
        scene.idle(20);

        // === Phase F — the strike ===========================================

        scene.world().modifyBlockEntity(pressPos, StampingPressBlockEntity.class,
            be -> be.pressingBehaviour.start(PressingBehaviour.Mode.BELT));
        // 120 strike ticks at 4 ticks per tick -> the head is down after 30
        scene.idle(30);

        scene.world().modifyBlockEntity(pressPos, StampingPressBlockEntity.class,
            be -> be.pressingBehaviour.makePressingParticleEffect(
                depotCenter.add(0, 8 / 16f, 0), ingot));
        scene.world().modifyBlockEntity(depotPos, DepotBlockEntity.class,
            be -> be.setHeldItem(pickaxeHead));
        scene.idle(40);

        scene.markAsFinished();
    }

    /**
     * The value box plays a sound when an item is put into it — in game that is
     * {@link SoundEvents#ITEM_FRAME_ADD_ITEM}, played by the filtering behaviour
     * when the player installs a filter. Ponder levels swallow sounds, so the
     * sound is played on the client level instead, at the player's position.
     */
    private static void playFilterInsertSound(SceneBuilder scene) {
        scene.addInstruction(s -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null || mc.player == null) return;
            mc.level.playSound(null, mc.player.getX(), mc.player.getY(), mc.player.getZ(),
                SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, .4f, .2f);
        });
    }
}
