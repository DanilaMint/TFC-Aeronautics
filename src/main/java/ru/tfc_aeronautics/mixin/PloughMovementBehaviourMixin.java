package ru.tfc_aeronautics.mixin;

import com.simibubi.create.content.contraptions.actors.plough.PloughMovementBehaviour;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import net.dries007.tfc.common.blocks.devices.AnvilBlock;
import net.dries007.tfc.common.blocks.rock.RockAnvilBlock;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import ru.tfc_aeronautics.advancement.AeronauticsAdvancements;

/**
 * Awards Create's {@code anvil_plough} advancement for TFC anvils.
 *
 * <p>Create awards that advancement from
 * {@code PloughMovementBehaviour#throwEntity}, but only when the thrown entity
 * is a falling <i>vanilla</i> {@code AnvilBlock}. In a TFC world there are no
 * vanilla anvils — the anvils are {@code tfc:rock/anvil/*} (rock anvils) and
 * {@code tfc:metal/anvil/*} plus this mod's own {@code tfc_aeronautics:metal/anvil/*}
 * (metal anvils).
 *
 * <p>Those blocks all carry a block entity, and blocks with a block entity never
 * fall, so they can never become a {@code FallingBlockEntity} — the upstream
 * check can never pass. The plough <i>does</i> break them while moving, so the
 * award is hooked onto {@code onBlockBroken} instead, where the broken block
 * state is handed to us directly.
 *
 * <p>The trigger used is {@code tfc_aeronautics:anvil_plough}; the upstream node
 * is overridden in {@code data/create/advancement/anvil_plough.json} to use it.
 */
@Mixin(PloughMovementBehaviour.class)
public abstract class PloughMovementBehaviourMixin
{
    @Inject(method = "onBlockBroken", at = @At("HEAD"))
    private void tfc_aeronautics$awardAnvilPlough(MovementContext context, BlockPos pos, BlockState brokenState, CallbackInfo ci)
    {
        Block block = brokenState.getBlock();
        if (!(block instanceof AnvilBlock) && !(block instanceof RockAnvilBlock))
            return;

        if (!(context.world instanceof ServerLevel level))
            return;

        level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(32))
            .forEach(player -> {
                if (player instanceof ServerPlayer serverPlayer)
                {
                    AeronauticsAdvancements.ANVIL_PLOUGH.trigger(serverPlayer);
                }
            });
    }
}
