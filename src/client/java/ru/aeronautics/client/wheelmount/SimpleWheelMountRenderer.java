package ru.aeronautics.client.wheelmount;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.offroad.content.components.TireLike;
import dev.ryanhcode.offroad.index.OffroadDataComponents;

import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;

import org.joml.Vector2d;

import ru.tfc_aeronautics.wheelmount.SimpleWheelMountBlockEntity;

/**
 * Renders the simple wheel mount: rotating shaft, telescoping sleeve and rod, hub
 * and the mounted tire.
 *
 * <p>Derived from offroad's {@code WheelMountRenderer} with the same transform math
 * and partial-model frames, minus the spring, steering diodes and value box (the
 * simple mount has neither redstone steering nor configurable suspension).
 */
public class SimpleWheelMountRenderer extends KineticBlockEntityRenderer<SimpleWheelMountBlockEntity> {

    public SimpleWheelMountRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected void renderSafe(SimpleWheelMountBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        final BlockState state = this.getRenderedBlockState(be);
        final RenderType type = this.getRenderType(be, state);
        renderRotatingBuffer(be, this.getRotatedModel(be, state), ms, buffer.getBuffer(type), light);

        final VertexConsumer vb = buffer.getBuffer(RenderType.solid());

        final Direction direction = state.getValue(BlockStateProperties.HORIZONTAL_FACING).getOpposite();

        final SuperByteBuffer sleeve = CachedBuffers.partial(SimpleWheelMountPartialModels.SLEEVE, state);
        final SuperByteBuffer rod = CachedBuffers.partial(SimpleWheelMountPartialModels.ROD, state);
        final SuperByteBuffer hub = CachedBuffers.partial(SimpleWheelMountPartialModels.HUB, state);

        final double wheelPivotOffsetHor = 10.0 / 16.0;

        final double horizontalWheelPosition = 22.0 / 16.0;
        final double verticalWheelPosition = -be.getLerpedExtension(partialTicks);

        final double teleMountHor = 0.0 / 16.0;
        final double teleMountVer = -6.0 / 16.0;

        final double teleAngle = Math.atan2(verticalWheelPosition - teleMountVer, horizontalWheelPosition - wheelPivotOffsetHor - teleMountHor);
        final double teleDistance = new Vector2d(verticalWheelPosition - teleMountVer, horizontalWheelPosition - wheelPivotOffsetHor - teleMountHor).length();

        ms.pushPose();
        TransformStack.of(ms)
                .center()
                .rotateYDegrees(AngleHelper.horizontalAngle(direction))
                .rotateXDegrees(AngleHelper.verticalAngle(direction))
                .uncenter();

        // telescoping sleeve and rod
        ms.pushPose();
        ms.translate(0.0, -6.0 / 16.0, 0.0);
        ms.translate(0.5, 0.5, 0.5);
        ms.mulPose(Axis.XP.rotation((float) teleAngle));
        ms.translate(-0.5, -0.5, -0.5);
        sleeve.light(light).renderInto(ms, vb);
        ms.translate(0.0, 0.0, -(teleDistance - 1.0));
        rod.light(light).renderInto(ms, vb);
        ms.popPose();

        // hub and wheel (no steering yaw: the simple mount does not steer)
        ms.pushPose();
        ms.translate(0.0, verticalWheelPosition, 26.0 / 16.0 - horizontalWheelPosition);

        ms.translate(0.5, 0.5, 0.5);
        ms.translate(-0.5, -0.5, -0.5);

        hub.light(light).renderInto(ms, vb);

        ms.translate(0.5, 0.5, 0.5);
        ms.translate(0.0, 0.0, -26.0 / 16.0f);

        final double signMultiplier = -be.getLerpedAngle(partialTicks)
                * (direction.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 1.0 : -1.0)
                * (direction.getAxis() == Direction.Axis.X ? 1.0 : -1.0);

        ms.mulPose(Axis.ZP.rotation((float) signMultiplier));

        final ItemStack itemStack = be.getHeldItem();
        final TireLike tireLike = itemStack.get(OffroadDataComponents.TIRE);
        if (tireLike != null) {
            final Vec3 rotation = tireLike.rotation();
            ms.mulPose(Axis.XP.rotation((float) Math.toRadians(rotation.x)));
            ms.mulPose(Axis.YP.rotation((float) Math.toRadians(rotation.y)));
            ms.mulPose(Axis.ZP.rotation((float) Math.toRadians(rotation.z)));

            if (tireLike.model().isPresent()) {
                final ResourceLocation model = tireLike.model().get();
                ms.translate(tireLike.offset().x, tireLike.offset().y, tireLike.offset().z);
                final SuperByteBuffer wheel = CachedBuffers.partial(PartialModel.of(model), state);
                wheel.light(light)
                        .translate(-0.5f, 0.0f, -0.5f)
                        .renderInto(ms, vb);
            } else {
                ms.translate(tireLike.offset().x, tireLike.offset().y, tireLike.offset().z);
                Minecraft.getInstance().getItemRenderer()
                        .renderStatic(
                                itemStack,
                                ItemDisplayContext.NONE,
                                light,
                                overlay,
                                ms,
                                buffer,
                                be.getLevel(),
                                0
                        );
            }
        }

        ms.popPose();

        ms.popPose();
    }

    @Override
    public int getViewDistance() {
        return 512;
    }

    @Override
    protected RenderType getRenderType(SimpleWheelMountBlockEntity be, BlockState state) {
        return RenderType.solid();
    }

    @Override
    protected SuperByteBuffer getRotatedModel(SimpleWheelMountBlockEntity te, BlockState state) {
        return CachedBuffers.partialFacing(AllPartialModels.SHAFT_HALF, te.getBlockState(), te.getBlockState()
                .getValue(BlockStateProperties.HORIZONTAL_FACING).getOpposite());
    }
}
