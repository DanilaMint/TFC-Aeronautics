package ru.tfc_aeronautics.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import net.createmod.catnip.ghostblock.GhostBlockParams;
import net.createmod.catnip.ghostblock.GhostBlockRenderer;
import net.createmod.catnip.ghostblock.GhostBlocks;
import net.createmod.catnip.impl.client.render.ColoringVertexConsumer;
import net.createmod.catnip.placement.PlacementClient;
import net.createmod.catnip.render.SuperRenderTypeBuffer;

import net.dries007.tfc.client.render.blockentity.AxleBlockEntityRenderer;
import net.dries007.tfc.common.blocks.rotation.AxleBlock;

/**
 * Semi-transparent ghost preview for wooden TFC axles in Create's placement assist.
 *
 * <p>TFC axles have an empty blockstate model (their look is drawn by a block entity
 * renderer), so Catnip's default ghost renderer would draw nothing. This renderer draws the
 * same textured axle cuboid as TFC does, rotated to the target axis and without spin.
 */
@OnlyIn(Dist.CLIENT)
public final class WoodenAxleGhostRenderer extends GhostBlockRenderer {

    private final BlockState state;
    private final BlockPos pos;

    private WoodenAxleGhostRenderer(BlockState state, BlockPos pos) {
        this.state = state;
        this.pos = pos;
    }

    public static void show(Object key, BlockState state, BlockPos pos) {
        // ticks=1 matches GhostBlocks.showGhostState's default: PlacementClient refreshes it every tick.
        GhostBlocks.getInstance().showGhost(key, new WoodenAxleGhostRenderer(state, pos),
            GhostBlockParams.of(state).at(pos).breathingAlpha(), 1);
    }

    @Override
    public void render(PoseStack ms, SuperRenderTypeBuffer buffer, Vec3 camera, GhostBlockParams params) {
        if (!(state.getBlock() instanceof AxleBlock axle)) {
            return;
        }

        ms.pushPose();
        ms.translate(pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z);
        ms.translate(0.5, 0.5, 0.5);
        ms.scale(0.85f, 0.85f, 0.85f);
        ms.translate(-0.5, -0.5, -0.5);

        float alpha = 0.75f * (float) GhostBlocks.getBreathingAlpha() * PlacementClient.getCurrentAlpha();
        VertexConsumer consumer = new ColoringVertexConsumer(
            buffer.getEarlyBuffer(RenderType.translucent()), 1f, 1f, 1f, alpha);
        MultiBufferSource source = type -> consumer;

        AxleBlockEntityRenderer.renderAxle(ms, source, axle, state.getValue(AxleBlock.AXIS),
            LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 0f);

        ms.popPose();
    }
}
