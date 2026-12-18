package ru.tfc_aeronautics.mixin;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;

import ru.tfc_aeronautics.wheel.WoodenWheelItem;

/**
 * Adds the wooden wheel condition line to Create's Engineer's Goggles overlay.
 *
 * <p>{@code WheelMountBlockEntity} extends {@link KineticBlockEntity}, which already
 * implements {@code IHaveGoggleInformation}: looking at a wheel mount with goggles
 * shows its kinetic stats. This mixin appends one more line — the percentage of durability
 * left on the mounted wooden wheel — when the held item is a {@link WoodenWheelItem}.
 * The mixin targets {@code KineticBlockEntity.addToGoggleTooltip} because that is where
 * the method is declared; the {@code instanceof} check limits the addition to wheel mounts.
 */
@Mixin(KineticBlockEntity.class)
public abstract class KineticBlockEntityGogglesMixin {

    @Inject(method = "addToGoggleTooltip", at = @At("RETURN"), cancellable = true)
    private void tfcAeronautics$woodenWheelCondition(final List<Component> tooltip, final boolean isPlayerSneaking,
                                                     final CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof WheelMountBlockEntity mount)) {
            return;
        }

        final ItemStack stack = mount.getHeldItem();
        if (!(stack.getItem() instanceof WoodenWheelItem)) {
            return;
        }

        final int max = stack.getMaxDamage();
        final int percent = max <= 0 ? 0 : Math.round((max - stack.getDamageValue()) * 100f / max);

        if (!tooltip.isEmpty()) {
            tooltip.add(Component.empty());
        }
        tooltip.add(Component.translatable("tfc_aeronautics.goggles.wooden_wheel.condition", percent)
            .withStyle(ChatFormatting.GRAY));

        // Show the overlay even when the kinetic info itself is disabled.
        cir.setReturnValue(true);
    }
}
