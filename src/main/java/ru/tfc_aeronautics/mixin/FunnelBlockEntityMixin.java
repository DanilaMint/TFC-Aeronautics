package ru.tfc_aeronautics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.simibubi.create.content.logistics.funnel.FunnelBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.inventory.InvManipulationBehaviour;

import ru.tfc_aeronautics.heater.HeaterItemHandler;

/**
 * Makes a funnel pull the <b>whole batch</b> out of a heater in one operation.
 *
 * <p>Create's {@code FunnelBlockEntity#getAmountToExtract()} asks for exactly one
 * item whenever the funnel has no active filter: the amount is taken from the
 * filter, and a filter-less funnel (the andesite one — only brass funnels carry a
 * filter slot) falls back to {@code 1}. {@code ItemHelper.extract} then stops at
 * the first slot that matched, so a funnel would carry a heater's eight finished
 * items out one by one, one every eight ticks.
 *
 * <p>When the funnel's current target inventory is a {@link HeaterItemHandler} we
 * raise that request to a full stack instead. The extraction mode stays
 * {@code UPTO}, which Create already returns for a filter-less funnel — so the
 * funnel takes every matching item that is actually finished, and no more:
 * cold slots are still filtered out by the heater's own hot gate.
 *
 * <p>An explicit filter count on a brass funnel is left alone — the player asked
 * for a specific amount, and a heater is no exception to that.
 */
@Mixin(FunnelBlockEntity.class)
public abstract class FunnelBlockEntityMixin {

    /** How many items a single extraction may carry — the vanilla stack size. */
    private static final int FULL_STACK = 64;

    @Shadow
    private InvManipulationBehaviour invManipulation;

    @Shadow
    private FilteringBehaviour filtering;

    @Inject(method = "getAmountToExtract", at = @At("HEAD"), cancellable = true)
    private void aeronautics$heaterWholeBatch(CallbackInfoReturnable<Integer> cir) {
        if (filtering != null && filtering.isActive()) {
            // The player set an explicit amount on a brass funnel — respect it.
            return;
        }
        if (invManipulation == null) {
            return;
        }
        if (invManipulation.getInventory() instanceof HeaterItemHandler) {
            cir.setReturnValue(FULL_STACK);
        }
    }
}
