package ru.tfc_aeronautics.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;

import com.simibubi.create.content.decoration.bracket.BracketBlock;

import net.dries007.tfc.common.blocks.rotation.AxleBlock;

/**
 * Lets Create's bracket item treat TFC wooden axles as shafts: the original
 * {@code getSuitableBracket} only recognises {@code AbstractSimpleShaftBlock} and fluid pipes.
 */
@Mixin(BracketBlock.class)
public abstract class BracketBlockMixin {

    @Inject(
        method = "getSuitableBracket(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/Direction;)Ljava/util/Optional;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void tfcAeronautics$woodenAxleBracket(BlockState blockState, Direction direction,
                                                 CallbackInfoReturnable<Optional<BlockState>> cir) {
        if (!(blockState.getBlock() instanceof AxleBlock)) {
            return;
        }
        Direction.Axis targetAxis = blockState.getValue(AxleBlock.AXIS);
        Direction.Axis directionAxis = direction.getAxis();
        if (targetAxis == directionAxis) {
            cir.setReturnValue(Optional.empty());
            return;
        }
        boolean alongFirst = directionAxis != Direction.Axis.Z ? targetAxis == Direction.Axis.Z : targetAxis == Direction.Axis.Y;
        BracketBlock self = (BracketBlock) (Object) this;
        cir.setReturnValue(Optional.of(self.defaultBlockState()
            .setValue(BracketBlock.TYPE, BracketBlock.BracketType.SHAFT)
            .setValue(DirectionalBlock.FACING, direction)
            .setValue(BracketBlock.AXIS_ALONG_FIRST_COORDINATE, !alongFirst)));
    }
}
