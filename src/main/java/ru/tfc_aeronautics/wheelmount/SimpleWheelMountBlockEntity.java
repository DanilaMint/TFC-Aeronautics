package ru.tfc_aeronautics.wheelmount;

import java.util.List;

import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Wheel mount with a fixed, maximum suspension strength and no redstone input.
 *
 * <p>All physics, tire storage and wooden-wheel wear are inherited. The only
 * behavioural change lives in {@link #addBehaviours}: the stock scroll behaviour is
 * removed from the block entity right after creation and pinned to the maximum
 * strength (180), so the spring is always rigid and the player cannot configure it.
 * The superclass still holds a reference to that behaviour and reads its value in
 * {@code sable$physicsTick}, so physics keeps working.
 */
public class SimpleWheelMountBlockEntity extends WheelMountBlockEntity {

    /** Upper bound of offroad's suspension strength slider. */
    private static final int MAX_SUSPENSION_STRENGTH = 180;

    public SimpleWheelMountBlockEntity(BlockPos pos, BlockState state) {
        super(SimpleWheelMountRegistration.SIMPLE_WHEEL_MOUNT_BE.get(), pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        super.addBehaviours(behaviours);

        final int before = behaviours.size();
        if (before > 0 && behaviours.get(before - 1) instanceof ScrollValueBehaviour strength) {
            behaviours.remove(before - 1);
            strength.value = MAX_SUSPENSION_STRENGTH;
        }
    }
}
