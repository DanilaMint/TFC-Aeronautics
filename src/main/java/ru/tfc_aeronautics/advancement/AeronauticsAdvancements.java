package ru.tfc_aeronautics.advancement;

import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import ru.tfc_aeronautics.TFCAeronautics;

/**
 * Registry of the mod's custom criterion triggers.
 *
 * <p>Modelled on TFC's {@code TFCAdvancements}: a {@link DeferredRegister} over
 * {@code Registries.TRIGGER_TYPE}, with a thin {@link Id} wrapper so that
 * gameplay code can award an advancement in one call.
 *
 * <p>Registered from {@link TFCAeronautics}.
 */
public final class AeronauticsAdvancements
{
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS =
        DeferredRegister.create(Registries.TRIGGER_TYPE, TFCAeronautics.MOD_ID);

    /**
     * Fired when a Create mechanical plough throws a TFC anvil (rock or metal).
     * Replaces Create's {@code create:anvil_plough_builtin}, which looks for the
     * vanilla {@code AnvilBlock} that does not exist in a TFC world.
     */
    public static final Id ANVIL_PLOUGH = registerGeneric("anvil_plough");

    public static Id registerGeneric(String name)
    {
        return new Id(TRIGGERS.register(name, GenericTrigger::new));
    }

    public record Id(DeferredHolder<CriterionTrigger<?>, GenericTrigger> holder)
    {
        public void trigger(ServerPlayer player)
        {
            holder.value().trigger(player);
        }
    }

    private AeronauticsAdvancements() {}
}
