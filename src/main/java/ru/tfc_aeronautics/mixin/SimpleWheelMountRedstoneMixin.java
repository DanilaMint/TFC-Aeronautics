package ru.tfc_aeronautics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

import ru.tfc_aeronautics.wheelmount.SimpleWheelMountBlockEntity;

/**
 * Makes the simple wheel mount ignore redstone.
 *
 * <p>The stock wheel mount reads redstone directly from the level: the signal above
 * brakes the wheel and side signals steer it. Redirecting every {@code getSignal}
 * call inside {@link WheelMountBlockEntity} to 0 for our subclass removes both,
 * as well as the client-side braking animation.
 */
@Mixin(WheelMountBlockEntity.class)
public abstract class SimpleWheelMountRedstoneMixin {

    @Redirect(
        method = {"sable$physicsTick", "tick", "getSteeringSignal"},
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;getSignal(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)I")
    )
    private int tfcAeronautics$ignoreRedstone(final Level level, final BlockPos pos, final Direction direction) {
        if ((Object) this instanceof SimpleWheelMountBlockEntity) {
            return 0;
        }
        return level.getSignal(pos, direction);
    }
}
