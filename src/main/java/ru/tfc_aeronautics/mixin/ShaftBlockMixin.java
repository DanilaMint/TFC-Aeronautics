package ru.tfc_aeronautics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;

import net.createmod.catnip.placement.IPlacementHelper;
import net.createmod.catnip.placement.PlacementHelpers;

import net.dries007.tfc.common.blocks.rotation.AxleBlock;

import ru.tfc_aeronautics.axle.WoodenAxleRegistration;

/**
 * Lets a wooden TFC axle be placed along a Create shaft with Create's placement assist,
 * mirroring how {@code create:shaft} extends itself.
 */
@Mixin(ShaftBlock.class)
public abstract class ShaftBlockMixin {

    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void tfcAeronautics$woodenAxlePlacement(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                                    Player player, InteractionHand hand, BlockHitResult hitResult,
                                                    CallbackInfoReturnable<ItemInteractionResult> cir) {
        if (player.isShiftKeyDown() || !player.mayBuild()) {
            return;
        }
        if (!(stack.getItem() instanceof BlockItem blockItem) || !(blockItem.getBlock() instanceof AxleBlock)) {
            return;
        }
        IPlacementHelper helper = PlacementHelpers.get(WoodenAxleRegistration.PLACEMENT_HELPER_ID);
        cir.setReturnValue(helper.getOffset(player, level, state, pos, hitResult)
            .placeInWorld(level, blockItem, player, hand, hitResult));
    }
}
