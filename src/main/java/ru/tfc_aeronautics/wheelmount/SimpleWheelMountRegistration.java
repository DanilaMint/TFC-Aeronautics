package ru.tfc_aeronautics.wheelmount;

import com.simibubi.create.api.stress.BlockStressValues;
import com.simibubi.create.content.contraptions.actors.roller.RollerBlockItem;

import dev.simulated_team.simulated.service.SimInventoryService;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;

import ru.tfc_aeronautics.TFCAeronautics;

/**
 * Registers the {@code tfc_aeronautics:simple_wheel_mount} block, its item and its
 * block entity type.
 */
public final class SimpleWheelMountRegistration {

    public static final DeferredRegister.Blocks BLOCKS =
        DeferredRegister.createBlocks(TFCAeronautics.MOD_ID);

    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems(TFCAeronautics.MOD_ID);

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, TFCAeronautics.MOD_ID);

    public static final DeferredHolder<Block, SimpleWheelMountBlock> SIMPLE_WHEEL_MOUNT =
        BLOCKS.register("simple_wheel_mount", () -> new SimpleWheelMountBlock(
            BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_GRAY)
                .strength(1.5F, 6.0F)
                .sound(SoundType.STONE)
                .noOcclusion()
                .isRedstoneConductor((state, level, pos) -> false)));

    public static final DeferredHolder<Item, BlockItem> SIMPLE_WHEEL_MOUNT_ITEM =
        ITEMS.register("simple_wheel_mount", () -> new RollerBlockItem(
            SIMPLE_WHEEL_MOUNT.get(), new Item.Properties()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SimpleWheelMountBlockEntity>> SIMPLE_WHEEL_MOUNT_BE =
        BLOCK_ENTITY_TYPES.register("simple_wheel_mount", SimpleWheelMountRegistration::createBlockEntityType);

    private static BlockEntityType<SimpleWheelMountBlockEntity> createBlockEntityType() {
        return BlockEntityType.Builder.of(
            SimpleWheelMountBlockEntity::new,
            SIMPLE_WHEEL_MOUNT.get()
        ).build(null);
    }

    private SimpleWheelMountRegistration() {}

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
        BLOCK_ENTITY_TYPES.register(bus);
        bus.addListener(SimpleWheelMountRegistration::onRegister);
    }

    private static void onRegister(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.BLOCK)) {
            BlockStressValues.IMPACTS.register(SIMPLE_WHEEL_MOUNT.get(), () -> 8.0);
        } else if (event.getRegistryKey().equals(Registries.BLOCK_ENTITY_TYPE)) {
            SimInventoryService.INSTANCE
                .registerInventory((SimpleWheelMountBlockEntity be, net.minecraft.core.Direction dir) -> be.getInventory())
                .accept(SIMPLE_WHEEL_MOUNT_BE.get());
        }
    }
}
