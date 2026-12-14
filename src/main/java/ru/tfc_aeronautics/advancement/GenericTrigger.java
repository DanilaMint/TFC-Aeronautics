package ru.tfc_aeronautics.advancement;

import java.util.Optional;

import com.mojang.serialization.Codec;

import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

/**
 * Fire-and-forget criterion trigger, modelled on TFC's
 * {@code net.dries007.tfc.util.advancements.GenericTrigger}.
 *
 * <p>The instance carries no conditions of its own beyond an optional player
 * predicate, so a JSON criterion is simply:
 *
 * <pre>{@code "criteria": { "0": { "trigger": "tfc_aeronautics:<name>" } }}</pre>
 *
 * <p>The trigger is fired from gameplay code via
 * {@link ru.tfc_aeronautics.advancement.AeronauticsAdvancements}.
 */
public class GenericTrigger extends SimpleCriterionTrigger<GenericTrigger.TriggerInstance>
{
    public static final Codec<TriggerInstance> CODEC = EntityPredicate.ADVANCEMENT_CODEC
        .optionalFieldOf("player")
        .xmap(TriggerInstance::new, TriggerInstance::player)
        .codec();

    @Override
    public Codec<TriggerInstance> codec()
    {
        return CODEC;
    }

    public void trigger(ServerPlayer player)
    {
        trigger(player, instance -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {}
}
