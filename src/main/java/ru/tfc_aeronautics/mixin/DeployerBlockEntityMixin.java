package ru.tfc_aeronautics.mixin;

import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blockentities.ScrapingBlockEntity;
import net.dries007.tfc.common.blocks.devices.ScrapingBlock;
import net.dries007.tfc.util.Helpers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.deployer.DeployerBlockEntity;
import com.simibubi.create.content.kinetics.deployer.DeployerFakePlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Lets a knife-holding deployer scrape a hide lying directly in front of it, without
 * the usual one-block gap.
 *
 * <p>Create always targets the block two cells ahead: {@code activate()} computes
 * {@code clickedPos = worldPosition.relative(direction, 2)}. With the
 * {@code tfc:scraping} block directly adjacent (deployer sitting on top of it facing
 * down, or standing right beside it), that target is the block behind the hide, so
 * the scraping block is never interacted with.
 *
 * <p>When the deployer holds a knife and the block two cells ahead is not a scraping
 * block, but the adjacent block is an unwaxed {@code tfc:scraping}, the distance is
 * shrunk to 1. Everything else (including the regular two-block reach and any
 * non-knife item) is left untouched.
 */
@Mixin(DeployerBlockEntity.class)
public abstract class DeployerBlockEntityMixin
{
    @ModifyArg(
        method = "activate",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/core/BlockPos;relative(Lnet/minecraft/core/Direction;I)Lnet/minecraft/core/BlockPos;"
        ),
        index = 1
    )
    private int tfcAeronautics$scrapeAdjacent(int distance)
    {
        if (distance != 2)
        {
            return distance;
        }
        final DeployerBlockEntity be = (DeployerBlockEntity) (Object) this;
        final DeployerFakePlayer player = be.getPlayer();
        final Level level = be.getLevel();
        if (player == null || level == null)
        {
            return distance;
        }
        if (!Helpers.isItem(player.getMainHandItem().getItem(), TFCTags.Items.TOOLS_KNIFE))
        {
            return distance;
        }

        final Direction facing = be.getBlockState().getValue(DirectionalKineticBlock.FACING);
        final BlockPos pos = be.getBlockPos();
        if (level.getBlockEntity(pos.relative(facing, 2)) instanceof ScrapingBlockEntity)
        {
            return distance;
        }
        final BlockPos adjacent = pos.relative(facing, 1);
        if (level.getBlockEntity(adjacent) instanceof ScrapingBlockEntity)
        {
            final BlockState state = level.getBlockState(adjacent);
            if (state.getBlock() instanceof ScrapingBlock && !state.getValue(ScrapingBlock.WAXED))
            {
                return 1;
            }
        }
        return distance;
    }
}
