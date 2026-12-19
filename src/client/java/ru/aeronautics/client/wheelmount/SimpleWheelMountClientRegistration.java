package ru.aeronautics.client.wheelmount;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import ru.tfc_aeronautics.TFCAeronautics;
import ru.tfc_aeronautics.wheelmount.SimpleWheelMountRegistration;

@EventBusSubscriber(modid = TFCAeronautics.MOD_ID, value = Dist.CLIENT)
public final class SimpleWheelMountClientRegistration {

    private SimpleWheelMountClientRegistration() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Force class init so the partial models are registered with Flywheel
        // before model baking runs.
        SimpleWheelMountPartialModels.SLEEVE.modelLocation();
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
            SimpleWheelMountRegistration.SIMPLE_WHEEL_MOUNT_BE.get(),
            SimpleWheelMountRenderer::new
        );
    }
}
