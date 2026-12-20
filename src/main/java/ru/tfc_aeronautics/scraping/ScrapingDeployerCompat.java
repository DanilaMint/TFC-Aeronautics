package ru.tfc_aeronautics.scraping;

import com.simibubi.create.content.kinetics.deployer.DeployerFakePlayer;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blockentities.ScrapingBlockEntity;
import net.dries007.tfc.common.blocks.devices.ScrapingBlock;
import net.dries007.tfc.util.Helpers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;

import ru.tfc_aeronautics.TFCAeronautics;

/**
 * Lets Create's deployer scrape hides lying in TFC's {@code tfc:scraping} block when it
 * holds a knife.
 *
 * <p>TFC picks the 4×4 cell from the player's look vector, which the deployer's fake
 * player cannot aim (its look ray produces the same cell every time, so the second
 * activation already fails). Instead, each activation scrapes the next untouched cell,
 * mirroring {@code ScrapingBlock#useItemOn}: set the cell via
 * {@link ScrapingBlockEntity#onClicked}, damage the knife and spawn the particles.
 * Real players keep the vanilla TFC path — only {@link DeployerFakePlayer} is handled.
 */
@EventBusSubscriber(modid = TFCAeronautics.MOD_ID)
public final class ScrapingDeployerCompat
{
    private ScrapingDeployerCompat() {}

    @SubscribeEvent
    public static void onUseItemOnBlock(UseItemOnBlockEvent event)
    {
        if (event.getUsePhase() != UseItemOnBlockEvent.UsePhase.BLOCK
            || event.getLevel().isClientSide
            || !(event.getPlayer() instanceof DeployerFakePlayer player))
            return;

        final Level level = event.getLevel();
        final BlockPos pos = event.getPos();
        if (!(level.getBlockEntity(pos) instanceof ScrapingBlockEntity scraping))
            return;

        final BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof ScrapingBlock) || state.getValue(ScrapingBlock.WAXED))
            return;

        final ItemStack knife = player.getItemInHand(event.getHand());
        if (!Helpers.isItem(knife.getItem(), TFCTags.Items.TOOLS_KNIFE))
            return;

        final int unscraped = ~scraping.getScrapedPositions() & 0xFFFF;
        if (unscraped == 0)
            return;

        final int bit = Integer.numberOfTrailingZeros(unscraped);
        final float hitX = ((bit & 3) + 0.5f) / 4f;
        final float hitZ = ((bit >> 2) + 0.5f) / 4f;
        if (!scraping.onClicked(hitX, hitZ))
            return;

        Helpers.damageItem(knife, player, event.getHand());
        if (level instanceof ServerLevel server)
        {
            server.sendParticles(
                new ItemParticleOption(ParticleTypes.ITEM, scraping.getInventory().getStackInSlot(0)),
                pos.getX() + hitX, pos.getY() + 0.0625, pos.getZ() + hitZ, 2,
                Helpers.triangle(level.random) / 2.0D,
                level.random.nextDouble() / 4.0D,
                Helpers.triangle(level.random) / 2.0D,
                0.15f
            );
        }
        event.cancelWithResult(ItemInteractionResult.sidedSuccess(level.isClientSide));
    }
}
