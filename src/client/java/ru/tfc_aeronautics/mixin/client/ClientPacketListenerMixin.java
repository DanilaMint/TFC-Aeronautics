package ru.tfc_aeronautics.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.state.BlockState;

import net.dries007.tfc.common.blockentities.ScrapingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Re-bakes the chunk section around a {@code tfc:scraping} block after the server syncs
 * its block entity.
 *
 * <p>TFC's {@code ScrapingBlockModel} bakes its 4×4 tiles into the section mesh from the
 * block entity's {@code positions}. Manual scraping works because the client runs
 * {@code ScrapingBlock#useItemOn} as prediction and calls {@code level.sendBlockUpdated}
 * on the {@code ClientLevel}, which marks the section dirty. A deployer scrapes only on
 * the server: the client receives the updated block entity packet, but the block state
 * does not change, so nothing triggers a re-mesh and the tiles stay stale until the
 * chunk happens to rebuild.
 *
 * <p>After the block entity data is applied, ask the client level to mark the section
 * dirty again — the same effect TFC's client-side prediction has.
 */
@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin
{
    @Inject(method = "handleBlockEntityData", at = @At("TAIL"))
    private void tfcAeronautics$refreshScrapingModel(ClientboundBlockEntityDataPacket packet, CallbackInfo ci)
    {
        final ClientLevel level = Minecraft.getInstance().level;
        if (level == null)
        {
            return;
        }
        final BlockPos pos = packet.getPos();
        if (level.getBlockEntity(pos) instanceof ScrapingBlockEntity)
        {
            final BlockState state = level.getBlockState(pos);
            level.sendBlockUpdated(pos, state, state, 0);
        }
    }
}
