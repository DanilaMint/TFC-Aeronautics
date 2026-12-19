package ru.tfc_aeronautics.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import com.simibubi.create.content.decoration.bracket.BracketedBlockEntityBehaviour;
import com.simibubi.create.content.decoration.encasing.EncasableBlock;
import com.simibubi.create.content.equipment.wrench.IWrenchableWithBracket;
import com.simibubi.create.content.kinetics.KineticNetwork;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntityTicker;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;

import net.dries007.tfc.common.blocks.rotation.AbstractShaftAxleBlock;
import net.dries007.tfc.common.blocks.rotation.AxleBlock;

import ru.tfc_aeronautics.axle.WoodenAxleBlockEntity;
import ru.tfc_aeronautics.axle.WoodenAxleRegistration;

/**
 * Turns TFC's wooden axle ({@code tfc:wood/axle/<wood>}) into a Create kinetic shaft:
 * it implements {@link IRotate}, spawns our {@link WoodenAxleBlockEntity} (which extends
 * {@code SimpleKineticBlockEntity}) instead of TFC's rotation node entity, and supports
 * Create casings and brackets like {@code create:shaft}.
 */
@Mixin(AxleBlock.class)
public abstract class AxleBlockMixin implements IRotate, IWrenchableWithBracket, EncasableBlock {

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(AxleBlock.AXIS);
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == state.getValue(AxleBlock.AXIS);
    }

    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WoodenAxleBlockEntity(WoodenAxleRegistration.WOODEN_AXLE_BE.get(), pos, state);
    }

    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (type == (BlockEntityType<?>) WoodenAxleRegistration.WOODEN_AXLE_BE.get()) {
            return new SmartBlockEntityTicker<>();
        }
        return null;
    }

    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (oldState.getBlock() != state.getBlock()) {
            return;
        }
        if (oldState.getValue(AxleBlock.AXIS) != state.getValue(AxleBlock.AXIS)) {
            return;
        }
        if (level.getBlockEntity(pos) instanceof KineticBlockEntity kbe) {
            kbe.preventSpeedUpdate = 2;
        }
    }

    public void updateIndirectNeighbourShapes(BlockState state, LevelAccessor level, BlockPos pos, int flags, int recursionLeft) {
        if (level.isClientSide()) {
            return;
        }
        if (!(level.getBlockEntity(pos) instanceof KineticBlockEntity kbe)) {
            return;
        }
        if (kbe.preventSpeedUpdate > 0) {
            return;
        }
        if (kbe.hasNetwork()) {
            KineticNetwork network = kbe.getOrCreateNetwork();
            if (network != null) {
                network.remove(kbe);
            }
        }
        kbe.detachKinetics();
        kbe.removeSource();
        kbe.clearKineticInformation();
        kbe.updateSpeed = true;
    }

    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (player.isShiftKeyDown() || !player.mayBuild()) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        return tryEncase(state, level, pos, stack, player, hand, hitResult);
    }

    @Override
    public InteractionResult onWrenched(BlockState state, UseOnContext context) {
        if (!(context.getLevel().getBlockEntity(context.getClickedPos()) instanceof KineticBlockEntity)) {
            return InteractionResult.PASS;
        }
        return IWrenchableWithBracket.super.onWrenched(state, context);
    }

    @Override
    public Optional<ItemStack> removeBracket(BlockGetter world, BlockPos pos, boolean inOnReplacedContext) {
        BracketedBlockEntityBehaviour behaviour = BlockEntityBehaviour.get(world, pos, BracketedBlockEntityBehaviour.TYPE);
        if (behaviour == null) {
            return Optional.empty();
        }
        BlockState bracket = behaviour.removeBracket(inOnReplacedContext);
        if (bracket == null) {
            return Optional.empty();
        }
        return Optional.of(new ItemStack(bracket.getBlock()));
    }

    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        boolean fluidOnlyChange = newState.getBlock() == state.getBlock()
            && newState.getValue(AxleBlock.AXIS) == state.getValue(AxleBlock.AXIS)
            && newState.hasProperty(AbstractShaftAxleBlock.FLUID)
            && state.getValue(AbstractShaftAxleBlock.FLUID) != newState.getValue(AbstractShaftAxleBlock.FLUID);
        if (state != newState && !isMoving && !fluidOnlyChange) {
            removeBracket(level, pos, true).ifPresent(stack -> Block.popResource(level, pos, stack));
        }
    }
}
