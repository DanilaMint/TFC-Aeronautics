package ru.tfc_aeronautics.axle;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import com.simibubi.create.api.contraption.transformable.TransformableBlockEntity;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.decoration.bracket.BracketedBlockEntityBehaviour;
import com.simibubi.create.content.kinetics.KineticNetwork;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.SimpleKineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;

import net.dries007.tfc.common.blocks.rotation.AxleBlock;

import ru.tfc_aeronautics.Config;
import ru.tfc_aeronautics.wheel.WoodenWheelRegistration;

/**
 * Create-kinetic block entity for TFC's wooden axles ({@code tfc:wood/axle/*}).
 *
 * <p>Behaves like a {@code create:shaft} relay (no stress impact) and supports Create's bracket
 * behaviour. When the consumed stress of its kinetic network exceeds
 * {@link Config#MAX_WOODEN_AXLE_STRESS}, one wooden axle in that network breaks to sever the
 * chain; only stress actually demanded by consumers counts, so an unloaded spinning axle never
 * breaks.
 */
public class WoodenAxleBlockEntity extends SimpleKineticBlockEntity implements TransformableBlockEntity {

    public WoodenAxleBlockEntity(BlockPos pos, BlockState state) {
        this(WoodenAxleRegistration.WOODEN_AXLE_BE.get(), pos, state);
    }

    public WoodenAxleBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        behaviours.add(new BracketedBlockEntityBehaviour(this, state -> state.getBlock() instanceof AxleBlock));
        super.addBehaviours(behaviours);
    }

    @Override
    public void transform(BlockEntity be, StructureTransform transform) {
        BracketedBlockEntityBehaviour bracketBehaviour = getBehaviour(BracketedBlockEntityBehaviour.TYPE);
        if (bracketBehaviour != null) {
            bracketBehaviour.transformBracket(transform);
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (level == null || level.isClientSide || isRemoved()) {
            return;
        }
        if (level.getBlockEntity(worldPosition) != this) {
            return;
        }
        if (!(getBlockState().getBlock() instanceof AxleBlock)) {
            return;
        }

        int limit = Config.MAX_WOODEN_AXLE_STRESS.get();
        if (limit <= 0 || !hasNetwork() || getTheoreticalSpeed() == 0f || stress <= limit) {
            return;
        }

        KineticNetwork network = getOrCreateNetwork();
        if (network == null) {
            return;
        }

        long gameTime = level.getGameTime();
        if (!WoodenAxleStressHandler.claim(network, gameTime)) {
            return;
        }

        WoodenAxleBlockEntity victim = selectVictim(network, gameTime);
        if (victim == null) {
            return;
        }

        // Break the chosen axle directly: it may not have ticked yet this tick, and the
        // per-network claim already guarantees only one axle snaps per tick.
        BlockPos victimPos = victim.getBlockPos();
        level.playSound(null, victimPos, WoodenWheelRegistration.BREAK_SOUND.get(), SoundSource.BLOCKS, 0.8f, 1.0f);
        level.destroyBlock(victimPos, false);
    }

    /**
     * Deterministically-random (seeded by network id and game tick) choice among all loaded
     * wooden axles of the network.
     */
    private WoodenAxleBlockEntity selectVictim(KineticNetwork network, long gameTime) {
        List<WoodenAxleBlockEntity> candidates = new ArrayList<>();
        for (KineticBlockEntity member : new ArrayList<>(network.members.keySet())) {
            if (!(member instanceof WoodenAxleBlockEntity axle)) {
                continue;
            }
            if (axle.isRemoved() || axle.getLevel() != level) {
                continue;
            }
            BlockPos pos = axle.getBlockPos();
            if (!level.isLoaded(pos)) {
                continue;
            }
            if (level.getBlockEntity(pos) != axle) {
                continue;
            }
            if (!(level.getBlockState(pos).getBlock() instanceof AxleBlock)) {
                continue;
            }
            candidates.add(axle);
        }
        if (candidates.isEmpty()) {
            return null;
        }
        candidates.sort(Comparator.comparingLong(axle -> axle.getBlockPos().asLong()));
        long networkId = network.id == null ? 0L : network.id;
        RandomSource random = RandomSource.create(networkId * 31L + gameTime);
        return candidates.get(random.nextInt(candidates.size()));
    }
}
