package ru.aeronautics.client.axle;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import ru.tfc_aeronautics.TFCAeronautics;
import ru.tfc_aeronautics.axle.WoodenAxleRegistration;

@EventBusSubscriber(modid = TFCAeronautics.MOD_ID, value = Dist.CLIENT)
public final class WoodenAxleClientRegistration {

    private WoodenAxleClientRegistration() {}

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
            WoodenAxleRegistration.WOODEN_AXLE_BE.get(),
            WoodenAxleRenderer::new
        );
    }
}
