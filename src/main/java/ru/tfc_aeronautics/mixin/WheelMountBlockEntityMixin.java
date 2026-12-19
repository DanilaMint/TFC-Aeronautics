package ru.tfc_aeronautics.mixin;

import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlock;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;

import ru.tfc_aeronautics.Config;
import ru.tfc_aeronautics.wheel.WoodenWheelItem;
import ru.tfc_aeronautics.wheel.WoodenWheelRegistration;

/**
 * Wears out wooden wheels mounted on a Create Offroad wheel mount.
 *
 * <p>Offroad's tires are indestructible, so a wooden wheel would otherwise be a
 * strictly better tire. Here every mounted {@link WoodenWheelItem} accumulates
 * damage while the vehicle rolls: the mount's physics tick tells us how fast the
 * contraption moves, and every {@link WoodenWheelItem#BLOCKS_PER_DAMAGE} blocks of
 * travel cost one damage point. The damage lives in the stack's
 * {@link DataComponents#DAMAGE} component, so the usual durability bar shows it and
 * the wear survives saving and loading.
 *
 * <p>Collisions also wear the wheel: the tick runs before each physics substep, so
 * comparing the velocity of this wheel's point on the body (linear plus rotational,
 * {@code v + ω × r}) with the one from the previous substep reveals a sudden change
 * caused by a contact impulse. Because an off-centre hit adds angular velocity,
 * wheels near the impact (e.g. the front hitting a wall) see a larger change than the
 * far ones and wear faster. A change above
 * {@link WoodenWheelItem#COLLISION_IMPACT_THRESHOLD} adds wear proportional to the
 * impact, so ramming a wall at speed damages the wheel far more than gentle driving.
 *
 * <p>The wear is scaled by {@link Config#WOODEN_WHEEL_WEAR_MULTIPLIER} (both the
 * rolling wear and the collision wear).
 *
 * <p>When the wheel reaches its maximum damage it breaks: the stack is removed from
 * the mount with a wooden break sound and the vehicle is left without a wheel on
 * that side.
 */
@Mixin(WheelMountBlockEntity.class)
public abstract class WheelMountBlockEntityMixin {

    /** Distance rolled since the last damage point, in blocks. */
    @Unique
    private double aeronautics$wearFraction;

    /** Velocity of this wheel's point at the previous physics substep, used to spot collision impacts. */
    @Unique
    private double aeronautics$lastVx, aeronautics$lastVy, aeronautics$lastVz;

    @Unique
    private boolean aeronautics$hasLastVelocity;

    @Inject(method = "sable$physicsTick", at = @At("HEAD"))
    private void aeronautics$wearWoodenWheel(final ServerSubLevel subLevel, final RigidBodyHandle handle,
                                             final double timeStep, final CallbackInfo ci) {
        final WheelMountBlockEntity self = (WheelMountBlockEntity) (Object) this;

        final ItemStack stack = self.getHeldItem();
        if (!(stack.getItem() instanceof WoodenWheelItem)) {
            this.aeronautics$hasLastVelocity = false;
            return;
        }

        // The physics tick runs before the physics step, so the delta against the previous
        // substep is the full velocity change caused by gravity, forces and contact impulses.
        // Use the velocity of this wheel's point (linear + angular) so that each wheel sees
        // the impact at its own distance from the centre of mass: the ones near the hit wear more.
        final Direction facing = self.getBlockState().getValue(WheelMountBlock.HORIZONTAL_FACING);
        final Vec3 localPos = self.getBlockPos().relative(facing).getCenter();
        final Vector3d velocity = Sable.HELPER.getVelocity(self.getLevel(), subLevel,
            JOMLConversion.toJOML(localPos), new Vector3d());
        final double vx = velocity.x;
        final double vy = velocity.y;
        final double vz = velocity.z;

        double impact = 0.0;
        if (this.aeronautics$hasLastVelocity) {
            final double dx = vx - this.aeronautics$lastVx;
            final double dy = vy - this.aeronautics$lastVy;
            final double dz = vz - this.aeronautics$lastVz;
            impact = Math.sqrt(dx * dx + dy * dy + dz * dz);
        }
        this.aeronautics$lastVx = vx;
        this.aeronautics$lastVy = vy;
        this.aeronautics$lastVz = vz;
        this.aeronautics$hasLastVelocity = true;

        final double wearMultiplier = Config.WOODEN_WHEEL_WEAR_MULTIPLIER.get();
        if (wearMultiplier <= 0.0) {
            return;
        }

        // A sudden velocity change above the threshold is a collision; it wears the wheel
        // in proportion to the impact.
        if (impact > WoodenWheelItem.COLLISION_IMPACT_THRESHOLD) {
            this.aeronautics$wearFraction += impact * WoodenWheelItem.COLLISION_BLOCKS_PER_SPEED * wearMultiplier;
        }

        // Rolling wear: blocks per second the contraption travels (same for every wheel).
        final double speed = handle.getLinearVelocity(new Vector3d()).length();
        if (speed > 1.0E-4) {
            this.aeronautics$wearFraction += speed * timeStep * wearMultiplier;
        }

        final int points = (int) (this.aeronautics$wearFraction / WoodenWheelItem.BLOCKS_PER_DAMAGE);
        if (points <= 0) {
            return;
        }
        this.aeronautics$wearFraction -= points * WoodenWheelItem.BLOCKS_PER_DAMAGE;

        final int damage = stack.getDamageValue() + points;
        if (damage >= stack.getMaxDamage()) {
            // The wheel breaks off the mount.
            self.getInventory().slot.setStack(ItemStack.EMPTY);
            self.getLevel().playSound(null, self.getBlockPos(), WoodenWheelRegistration.BREAK_SOUND.get(),
                SoundSource.BLOCKS, 0.8f, 1.0f);
        } else {
            stack.set(DataComponents.DAMAGE, damage);
            // Push the new damage value to the client so the durability bar updates.
            self.getInventory().setChanged();
        }
    }
}
