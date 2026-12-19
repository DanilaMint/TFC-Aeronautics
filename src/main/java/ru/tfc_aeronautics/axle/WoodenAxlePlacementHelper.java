package ru.tfc_aeronautics.axle;

import java.util.function.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.kinetics.simpleRelays.AbstractSimpleShaftBlock;
import com.simibubi.create.foundation.placement.PoleHelper;

import net.createmod.catnip.placement.PlacementOffset;

import net.dries007.tfc.common.blocks.rotation.AxleBlock;

import ru.tfc_aeronautics.client.WoodenAxleGhostRenderer;

/**
 * Create's shaft placement assist for TFC wooden axles: while holding an axle (or a Create
 * shaft) and looking at another axle (or a Create shaft), suggests placing the next segment
 * along its axis — the same {@link PoleHelper} behaviour as {@code create:shaft}.
 */
public class WoodenAxlePlacementHelper extends PoleHelper<Direction.Axis> {

    public WoodenAxlePlacementHelper() {
        super(state -> isShaftLike(state),
            state -> state.getValue(AxleBlock.AXIS),
            AxleBlock.AXIS);
    }

    private static boolean isShaftLike(BlockState state) {
        return state.getBlock() instanceof AxleBlock
            || AllBlocks.SHAFT.has(state)
            || AllBlocks.POWERED_SHAFT.has(state);
    }

    @Override
    public Predicate<ItemStack> getItemPredicate() {
        return stack -> stack.getItem() instanceof BlockItem blockItem
            && (blockItem.getBlock() instanceof AxleBlock
                || blockItem.getBlock() instanceof AbstractSimpleShaftBlock);
    }

    @Override
    public Predicate<BlockState> getStatePredicate() {
        return WoodenAxlePlacementHelper::isShaftLike;
    }

    @Override
    public void renderAt(BlockPos pos, BlockState state, BlockHitResult ray, PlacementOffset offset) {
        if (!offset.hasGhostState()) {
            return;
        }
        BlockState ghost = offset.getTransform().apply(offset.getGhostState());
        if (ghost.getBlock() instanceof AxleBlock) {
            if (FMLEnvironment.dist == Dist.CLIENT) {
                WoodenAxleGhostRenderer.show(this, ghost, offset.getBlockPos());
            }
        } else {
            // Create shaft ghost: its blockstate has a real model, use Catnip's renderer.
            displayGhost(offset);
        }
    }
}
