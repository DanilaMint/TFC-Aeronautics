package ru.tfc_aeronautics.power_loom;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;

import com.simibubi.create.api.stress.BlockStressValues;

import net.dries007.tfc.common.blocks.TFCBlocks;

import ru.tfc_aeronautics.TFCAeronautics;

/**
 * Registers the Create-kinetic block entity type for TFC's {@code tfc:power_loom}, its item-handler
 * capability (Create funnels / vanilla hoppers) and its Create stress impact.
 *
 * <p>The block itself stays TFC's {@code tfc:power_loom}; {@code PowerLoomBlockMixin} points its
 * block-entity creation and ticker at {@link PowerLoomKineticBlockEntity}.
 */
public final class PowerLoomKineticRegistration {

    /** Stress impact (SU at 1 RPM) consumed by a powered loom. */
    public static final double STRESS_IMPACT = 4.0;

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, TFCAeronautics.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PowerLoomKineticBlockEntity>> POWER_LOOM_BE =
        BLOCK_ENTITY_TYPES.register("power_loom", PowerLoomKineticRegistration::createBlockEntityType);

    private PowerLoomKineticRegistration() {}

    private static BlockEntityType<PowerLoomKineticBlockEntity> createBlockEntityType() {
        return BlockEntityType.Builder.of(
            PowerLoomKineticBlockEntity::new,
            TFCBlocks.POWER_LOOM.get()
        ).build(null);
    }

    public static void register(IEventBus bus) {
        BLOCK_ENTITY_TYPES.register(bus);
        bus.addListener(PowerLoomKineticRegistration::registerCapabilities);
        bus.addListener(PowerLoomKineticRegistration::registerStress);
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
            Capabilities.ItemHandler.BLOCK,
            POWER_LOOM_BE.get(),
            (be, ctx) -> be.getSidedInventory(ctx)
        );
    }

    private static void registerStress(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.BLOCK_ENTITY_TYPE)) {
            BlockStressValues.IMPACTS.register(TFCBlocks.POWER_LOOM.get(), () -> STRESS_IMPACT);
        }
    }
}
