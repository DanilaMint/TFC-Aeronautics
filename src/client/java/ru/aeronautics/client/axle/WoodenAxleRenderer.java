package ru.aeronautics.client.axle;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

import com.simibubi.create.content.decoration.bracket.BracketedBlockEntityBehaviour;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;

import net.dries007.tfc.client.render.blockentity.AxleBlockEntityRenderer;
import net.dries007.tfc.common.blocks.rotation.AxleBlock;

import ru.tfc_aeronautics.axle.WoodenAxleBlockEntity;

/**
 * Draws TFC's wooden axle (its blockstate is {@code tfc:block/empty}, all rendering is BER)
 * rotating at the kinetic speed of our block entity, plus an optional Create bracket.
 */
public class WoodenAxleRenderer implements BlockEntityRenderer<WoodenAxleBlockEntity> {

    public WoodenAxleRenderer(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(WoodenAxleBlockEntity be, float partialTick, PoseStack pose, MultiBufferSource buffer,
                       int packedLight, int packedOverlay) {
        BlockState state = be.getBlockState();
        if (be.getLevel() == null || !(state.getBlock() instanceof AxleBlock axleBlock)) {
            return;
        }

        Direction.Axis axis = state.getValue(AxleBlock.AXIS);
        // Create's angle helper returns radians (time * speed * 3/10 + offset) / 180 * pi.
        float angle = KineticBlockEntityRenderer.getAngleForBe(be, be.getBlockPos(), axis);
        AxleBlockEntityRenderer.renderAxle(pose, buffer, axleBlock, axis, packedLight, packedOverlay, angle);

        BracketedBlockEntityBehaviour bracketBehaviour = be.getBehaviour(BracketedBlockEntityBehaviour.TYPE);
        if (bracketBehaviour != null) {
            BlockState bracket = bracketBehaviour.getBracket();
            if (bracket != null) {
                Minecraft.getInstance().getBlockRenderer()
                    .renderSingleBlock(bracket, pose, buffer, packedLight, packedOverlay);
            }
        }
    }
}
