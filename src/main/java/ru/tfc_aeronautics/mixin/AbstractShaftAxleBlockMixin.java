package ru.tfc_aeronautics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

import net.dries007.tfc.common.blocks.rotation.AbstractShaftAxleBlock;
import net.dries007.tfc.common.blocks.rotation.AxleBlock;

import ru.tfc_aeronautics.axle.WoodenAxleEncased;

/**
 * Adds the {@code encased} property to TFC's plain wooden axle only (not bladed/encased axles),
 * letting it carry its Create casing in the block state.
 */
@Mixin(AbstractShaftAxleBlock.class)
public abstract class AbstractShaftAxleBlockMixin {

    @Inject(method = "createBlockStateDefinition", at = @At("TAIL"))
    private void tfcAeronautics$woodenAxleEncasedProperty(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        if ((Object) this instanceof AxleBlock) {
            builder.add(WoodenAxleEncased.ENCASED);
        }
    }
}
