package ru.tfc_aeronautics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import net.dries007.tfc.common.blocks.devices.DeviceBlock;
import net.dries007.tfc.common.blocks.devices.PowerLoomBlock;

import ru.tfc_aeronautics.power_loom.PowerLoomKineticBlockEntity;

/**
 * Ejects the contents of our {@code tfc:power_loom} replacement block entity when the block is
 * broken, matching TFC's {@code InventoryRemoveBehavior.DROP} for its own inventory block
 * entities (TFC's {@code DeviceBlock.onRemove} only knows {@code InventoryBlockEntity}).
 */
@Mixin(DeviceBlock.class)
public abstract class DeviceBlockMixin {

    @Inject(method = "onRemove", at = @At("HEAD"))
    private void tfcAeronautics$dropPowerLoomInventory(BlockState state, Level level, BlockPos pos,
                                                       BlockState newState, boolean isMoving, CallbackInfo ci) {
        if ((Object) this instanceof PowerLoomBlock && state.getBlock() != newState.getBlock()) {
            if (level.getBlockEntity(pos) instanceof PowerLoomKineticBlockEntity loom) {
                loom.ejectInventory();
            }
        }
    }
}
