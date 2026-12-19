package ru.aeronautics.client.wheelmount;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;

import net.minecraft.resources.ResourceLocation;

import ru.tfc_aeronautics.TFCAeronautics;

/**
 * Partial models of the simple wheel mount, baked from
 * {@code assets/tfc_aeronautics/models/block/simple_wheel_mount/*.json}.
 */
public final class SimpleWheelMountPartialModels {

    public static final PartialModel SLEEVE =
        PartialModel.of(ResourceLocation.fromNamespaceAndPath(TFCAeronautics.MOD_ID, "block/simple_wheel_mount/sleeve"));
    public static final PartialModel ROD =
        PartialModel.of(ResourceLocation.fromNamespaceAndPath(TFCAeronautics.MOD_ID, "block/simple_wheel_mount/rod"));
    public static final PartialModel HUB =
        PartialModel.of(ResourceLocation.fromNamespaceAndPath(TFCAeronautics.MOD_ID, "block/simple_wheel_mount/hub"));

    private SimpleWheelMountPartialModels() {}
}
