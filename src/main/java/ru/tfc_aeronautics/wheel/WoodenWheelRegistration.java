package ru.tfc_aeronautics.wheel;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.index.OffroadDataComponents;

import ru.tfc_aeronautics.TFCAeronautics;

/**
 * Registers one wooden wheel per TFC wood species — twenty wheels in total.
 *
 * <p>Item ids follow the TFC-style dotted path {@code wood/wheel/<wood>} so that the
 * per-wood naming matches the rest of the mod's wood inventory (planks, lumber,
 * brackets).
 *
 * <p>Every wheel is a {@link WoodenWheelItem}: it carries offroad's {@code offroad:tire}
 * component with the vanilla tire radius, so the wheel mount treats it like a rubber
 * tire, and it has durability — the wear is applied by
 * {@link ru.tfc_aeronautics.mixin.WheelMountBlockEntityMixin}.
 *
 * <p>The component's rotation is {@code (0, 0, 0)} on purpose: offroad's stock tire is
 * modelled lying flat and the mount's renderer stands it up with a 90° X rotation, while
 * our wheel model is authored standing (disc in the XY plane, axle along Z). With no
 * rotation of its own the wheel therefore ends up on the mount exactly like the rubber
 * tire it replaces.
 */
public final class WoodenWheelRegistration {

    public static final List<String> WOODS = List.of(
        "acacia", "ash", "aspen", "birch", "blackwood", "chestnut",
        "douglas_fir", "hickory", "kapok", "mangrove", "maple", "oak",
        "palm", "pine", "rosewood", "sequoia", "spruce", "sycamore",
        "white_cedar", "willow"
    );

    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems(TFCAeronautics.MOD_ID);

    public static final DeferredRegister<SoundEvent> SOUNDS =
        DeferredRegister.create(Registries.SOUND_EVENT, TFCAeronautics.MOD_ID);

    /** Wooden cracking sound played when a worn-out wheel breaks off the mount. */
    public static final DeferredHolder<SoundEvent, SoundEvent> BREAK_SOUND = SOUNDS.register(
        "wood/break",
        () -> SoundEvent.createVariableRangeEvent(
            ResourceLocation.fromNamespaceAndPath(TFCAeronautics.MOD_ID, "wood/break")));

    private static final Map<String, DeferredHolder<Item, WoodenWheelItem>> WHEELS_INTERNAL =
        new LinkedHashMap<>();

    static {
        for (String wood : WOODS) {
            DeferredHolder<Item, WoodenWheelItem> wheel = ITEMS.register("wood/wheel/" + wood,
                () -> new WoodenWheelItem(new Item.Properties()
                    .stacksTo(1)
                    .durability(WoodenWheelItem.DURABILITY)
                    .component(OffroadDataComponents.TIRE, new TireLike(
                        WoodenWheelItem.RADIUS,
                        new Vec3(0, 0, 0),
                        Vec3.ZERO,
                        null))));
            WHEELS_INTERNAL.put(wood, wheel);
        }
    }

    public static final Map<String, DeferredHolder<Item, WoodenWheelItem>> WHEELS =
        Map.copyOf(WHEELS_INTERNAL);

    private WoodenWheelRegistration() {}

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
        SOUNDS.register(bus);
    }
}
