package ru.tfc_aeronautics.axle;

import java.util.concurrent.atomic.AtomicReference;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.decoration.encasing.EncasableBlock;
import com.simibubi.create.content.decoration.encasing.EncasedBlock;
import com.simibubi.create.content.decoration.encasing.EncasingRegistry;

import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.wood.Wood;

import ru.tfc_aeronautics.TFCAeronautics;

/**
 * Registers the Create-kinetic block entity type for TFC's wooden axles and wires the
 * axles into Create's casing system.
 *
 * <p>The blocks themselves stay TFC's {@code tfc:wood/axle/<wood>} (see {@code AxleBlockMixin});
 * only the block entity is ours, so one shared {@link BlockEntityType} lists all twenty axles.
 */
public final class WoodenAxleRegistration {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, TFCAeronautics.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WoodenAxleBlockEntity>> WOODEN_AXLE_BE =
        BLOCK_ENTITY_TYPES.register("wooden_axle", WoodenAxleRegistration::createBlockEntityType);

    private WoodenAxleRegistration() {}

    private static BlockEntityType<WoodenAxleBlockEntity> createBlockEntityType() {
        // The BE constructor needs the type that is still being built; defer it through the
        // reference, same pattern as ChainConveyorRegistration.
        AtomicReference<BlockEntityType<WoodenAxleBlockEntity>> ref = new AtomicReference<>();
        BlockEntityType<WoodenAxleBlockEntity> type = BlockEntityType.Builder.of(
            (pos, state) -> new WoodenAxleBlockEntity(ref.get(), pos, state),
            woodenAxleBlocks()
        ).build(null);
        ref.set(type);
        return type;
    }

    private static Block[] woodenAxleBlocks() {
        return TFCBlocks.WOODS.values().stream()
            .map(map -> map.get(Wood.BlockType.AXLE).get())
            .toArray(Block[]::new);
    }

    public static void register(IEventBus bus) {
        BLOCK_ENTITY_TYPES.register(bus);
        bus.addListener(WoodenAxleRegistration::onCommonSetup);
    }

    private static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            for (Block axle : woodenAxleBlocks()) {
                addEncasing(axle, AllBlocks.ANDESITE_ENCASED_SHAFT.get());
                addEncasing(axle, AllBlocks.BRASS_ENCASED_SHAFT.get());
            }
        });
    }

    @SuppressWarnings("unchecked")
    private static void addEncasing(Block encasable, Block encased) {
        // AxleBlock implements EncasableBlock through AxleBlockMixin; encased blocks are Create's
        // regular EncasedShaftBlock instances.
        EncasingRegistry.addVariant((Block & EncasableBlock) encasable, (Block & EncasedBlock) encased);
    }
}
