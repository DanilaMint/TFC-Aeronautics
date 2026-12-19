package ru.tfc_aeronautics;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Configuration for the aeronautics mod.
 * Values are loaded from common.toml under the config directory.
 */
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue TFC_FUEL_IN_ENGINES = BUILDER
            .comment("If true, TFC fuel items (looked up via Fuel.get) burn in any machine that calls ItemStack.getBurnTime, including simulated:portable_engine, with duration × purity ticks. Disable if a pack needs vanilla burn times.")
            .define("tfcFuelInEngines", true);

    public static final ModConfigSpec.DoubleValue RESIN_DROP_CHANCE = BUILDER
            .comment("Chance that stripping (right-clicking with an axe) a resin-bearing log drops a resin clump. 0.15 = 15%.")
            .defineInRange("resinDropChance", 0.15, 0.0, 1.0);

    public static final ModConfigSpec.DoubleValue LATEX_DROP_CHANCE = BUILDER
            .comment("Chance that stripping (right-clicking with an axe) a hevea/kapok log drops a latex clump. 0.15 = 15%.")
            .defineInRange("latexDropChance", 0.15, 0.0, 1.0);

    public static final ModConfigSpec.BooleanValue SHAFT_DAMAGE_ENABLED = BUILDER
            .comment("Whether touching a bare spinning shaft or cogwheel hurts. Encased ones are always safe.")
            .define("shaftDamageEnabled", true);

    public static final ModConfigSpec.DoubleValue SHAFT_DAMAGE_START_RPM = BUILDER
            .comment("Minimum rotation speed (RPM) at which a bare shaft starts dealing damage.")
            .defineInRange("shaftDamageStartRpm", 128.0, 0.0, 1024.0);

    public static final ModConfigSpec.DoubleValue SHAFT_DAMAGE_LETHAL_RPM = BUILDER
            .comment("Rotation speed (RPM) at which a bare shaft deals shaftDamageLethal. Damage keeps growing above this.")
            .defineInRange("shaftDamageLethalRpm", 256.0, 1.0, 1024.0);

    public static final ModConfigSpec.DoubleValue SHAFT_DAMAGE_LETHAL = BUILDER
            .comment("Damage in HP dealt at shaftDamageLethalRpm. ~6.67 is roughly a third of an unarmoured player's HP.")
            .defineInRange("shaftDamageLethal", 6.67, 0.0, 1000.0);

    public static final ModConfigSpec.DoubleValue SHAFT_DAMAGE_MULTIPLIER = BUILDER
            .comment("Multiplier applied to the whole shaft damage curve. 1.0 = as configured above.")
            .defineInRange("shaftDamageMultiplier", 1.0, 0.0, 100.0);

    public static final ModConfigSpec.DoubleValue SHAFT_KNOCKBACK_BASE = BUILDER
            .comment("Base sideways impulse applied when a shaft hits you.")
            .defineInRange("shaftKnockbackBase", 0.15, 0.0, 2.0);

    public static final ModConfigSpec.DoubleValue SHAFT_KNOCKBACK_PER_RPM = BUILDER
            .comment("Extra knockback impulse per RPM above shaftDamageStartRpm.")
            .defineInRange("shaftKnockbackPerRpm", 0.0025, 0.0, 0.1);

    public static final ModConfigSpec.DoubleValue SHAFT_SOUND_VOLUME = BUILDER
            .comment("Volume of the sound played when a shaft hits an entity. 0.0 = silent.")
            .defineInRange("shaftSoundVolume", 0.5, 0.0, 1.0);

    public static final ModConfigSpec.DoubleValue HEATER_SPEED_MULTIPLIER = BUILDER
            .comment("Multiplier on heating speed for the tfc_aeronautics:heater block. "
                    + "Scales TFC's HeatCapability.addTemp `modifier` (default 3) so the per-tick heating "
                    + "rate (`modifier / heatCapacity`) is multiplied by this value, and scales the temperature "
                    + "handed to HeatCapability.provideHeatTo (block above). 1.0 = as currently; "
                    + "2.0 = roughly twice as fast heating; 0.0 = item in slot 0 (and block above) is set "
                    + "instantly to the knob value (maxTemperature) in one tick; if a HeatingRecipe fires at that "
                    + "temperature, it transforms the item normally. The knob must be set to at least the recipe's "
                    + "required temperature for the recipe to fire.")
            .defineInRange("heaterSpeedMultiplier", 1.0, 0.0, 10.0);

    public static final ModConfigSpec.IntValue DISTILLATING_WARMUP_TICKS = BUILDER
            .comment("Ticks the condenser coil spends in WARMUP before locking the tank and starting the run. "
                    + "Any change to the tank's fluid contents while warming up restarts the timer. "
                    + "Default 200 = 10 seconds at 20 tps.")
            .defineInRange("distillatingWarmupTicks", 200, 0, 72000);

    public static final ModConfigSpec.DoubleValue WOODEN_WHEEL_WEAR_MULTIPLIER = BUILDER
            .comment("Multiplier on how fast wooden wheels wear out (rolling and collisions). "
                    + "1.0 = 1 damage point per 20 blocks of travel; 2.0 = twice as fast; "
                    + "0.0 = wooden wheels never wear out.")
            .defineInRange("woodenWheelWearMultiplier", 1.0, 0.0, 100.0);

    public static final ModConfigSpec.IntValue MAX_WOODEN_AXLE_STRESS = BUILDER
            .comment("Maximum consumed stress (SU) of the kinetic network a TFC wooden axle "
                    + "(tfc:wood/axle/*) is in before one such axle in that network snaps and breaks "
                    + "the chain. Only stress demanded by consumers counts — a spinning axle with no "
                    + "load never breaks. 0 = never breaks.")
            .defineInRange("maxWoodenAxleStress", 512, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec SPEC = BUILDER.build();

    @EventBusSubscriber(modid = TFCAeronautics.MOD_ID)
    public static class ConfigEvents {
        @SubscribeEvent
        public static void onConfigLoad(ModConfigEvent.Loading event) {
            TFCAeronautics.LOGGER.info("Loading aeronautics config");
        }

        @SubscribeEvent
        public static void onConfigReload(ModConfigEvent.Reloading event) {
            TFCAeronautics.LOGGER.info("Reloading aeronautics config");
        }
    }
}