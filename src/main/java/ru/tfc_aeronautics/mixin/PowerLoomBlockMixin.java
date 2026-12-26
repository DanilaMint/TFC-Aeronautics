package ru.tfc_aeronautics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import com.simibubi.create.content.kinetics.KineticNetwork;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntityTicker;

import net.dries007.tfc.common.blockentities.TFCBlockEntities;
import net.dries007.tfc.common.blockentities.rotation.PowerLoomBlockEntity;
import net.dries007.tfc.common.blocks.devices.PowerLoomBlock;

import ru.tfc_aeronautics.power_loom.PowerLoomKineticBlockEntity;
import ru.tfc_aeronautics.power_loom.PowerLoomKineticRegistration;

/**
 * Turns TFC's {@code tfc:power_loom} into a Create kinetic consumer on its existing power port.
 *
 * <p>The port is TFC's own connection side, {@code FACING.getClockWise()} (the right side of a
 * placed loom, where TFC's {@code side_port} texture sits): {@link #hasShaftTowards} accepts a
 * Create shaft/cogwheel only on that face and {@link #getRotationAxis} reports its axis.
 *
 * <p>{@link #newBlockEntity} spawns our {@link PowerLoomKineticBlockEntity} (a
 * {@code KineticBlockEntity} carrying the ported weaving logic) instead of TFC's block entity;
 * TFC's block entity type is still handled in {@link #getTicker} so pre-existing looms in old
 * saves keep ticking.
 */
@Mixin(PowerLoomBlock.class)
public abstract class PowerLoomBlockMixin implements IRotate {

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(PowerLoomBlock.FACING).getClockWise().getAxis();
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face == state.getValue(PowerLoomBlock.FACING).getClockWise();
    }

    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PowerLoomKineticBlockEntity(pos, state);
    }

    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> givenType) {
        if (givenType == PowerLoomKineticRegistration.POWER_LOOM_BE.get()) {
            return new SmartBlockEntityTicker<>();
        }
        if (givenType == TFCBlockEntities.POWER_LOOM.get()) {
            // Legacy TFC block entity from a world saved before this compat: keep it weaving.
            return (BlockEntityTicker<T>) (BlockEntityTicker<PowerLoomBlockEntity>) PowerLoomBlockEntity::powerLoomTick;
        }
        return null;
    }

    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void tfcAeronautics$usePowerLoom(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                             Player player, InteractionHand hand, BlockHitResult hitResult,
                                             CallbackInfoReturnable<ItemInteractionResult> cir) {
        if (level.getBlockEntity(pos) instanceof PowerLoomKineticBlockEntity loom) {
            loom.onRightClick(player);
            cir.setReturnValue(ItemInteractionResult.sidedSuccess(level.isClientSide));
        }
    }

    @Override
    public BlockState getRotatedBlockState(BlockState originalState, Direction targetedFace) {
        // Same behaviour as the stamping press: the Create wrench turns the loom in place.
        if (!originalState.hasProperty(PowerLoomBlock.FACING)) {
            return originalState;
        }
        return originalState.setValue(PowerLoomBlock.FACING, originalState.getValue(PowerLoomBlock.FACING).getClockWise());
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
            final KineticNetwork network = kbe.getOrCreateNetwork();
            if (network != null) {
                network.remove(kbe);
            }
        }
        kbe.detachKinetics();
        kbe.removeSource();
        kbe.clearKineticInformation();
        kbe.updateSpeed = true;
    }
}
