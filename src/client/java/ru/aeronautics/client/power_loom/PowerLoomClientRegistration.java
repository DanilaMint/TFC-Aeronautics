package ru.aeronautics.client.power_loom;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import ru.tfc_aeronautics.TFCAeronautics;
import ru.tfc_aeronautics.power_loom.PowerLoomKineticRegistration;

/**
 * Registers the block entity renderer for our Create-kinetic replacement of TFC's power loom.
 * TFC's own renderer stays bound to TFC's {@code TFCBlockEntities.POWER_LOOM} type for legacy
 * block entities from old saves.
 */
@EventBusSubscriber(modid = TFCAeronautics.MOD_ID, value = Dist.CLIENT)
public final class PowerLoomClientRegistration {

    private PowerLoomClientRegistration() {}

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
            PowerLoomKineticRegistration.POWER_LOOM_BE.get(),
            PowerLoomRenderer::new
        );
    }
}
