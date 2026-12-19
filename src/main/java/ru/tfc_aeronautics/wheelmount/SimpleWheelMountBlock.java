package ru.tfc_aeronautics.wheelmount;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import com.simibubi.create.content.kinetics.base.HorizontalKineticBlock;
import com.simibubi.create.content.schematics.requirement.ItemRequirement;
import com.simibubi.create.foundation.block.IBE;

import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlock;
import dev.ryanhcode.offroad.content.blocks.wheel_mount.WheelMountBlockEntity;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Cheap counterpart of {@code offroad:wheel_mount}.
 *
 * <p>Everything the stock mount does (facing, kinetic input, inserting and swapping
 * tires, dropping the held wheel on break) is inherited from {@link WheelMountBlock};
 * the differences live in {@link SimpleWheelMountBlockEntity} (fixed suspension
 * strength), the redstone mixin and the separate renderer.
 */
public class SimpleWheelMountBlock extends WheelMountBlock {

    public SimpleWheelMountBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntityType<? extends WheelMountBlockEntity> getBlockEntityType() {
        return SimpleWheelMountRegistration.SIMPLE_WHEEL_MOUNT_BE.get();
    }

    @Override
    public ItemRequirement getRequiredItems(BlockState state, @Nullable BlockEntity blockEntity) {
        final ItemStack mountStack = new ItemStack(SimpleWheelMountRegistration.SIMPLE_WHEEL_MOUNT_ITEM.get());
        if (blockEntity instanceof WheelMountBlockEntity wmbe) {
            final ItemStack heldItem = wmbe.getHeldItem();
            if (!heldItem.isEmpty()) {
                return new ItemRequirement(List.of(
                    new ItemRequirement.StackRequirement(mountStack, ItemRequirement.ItemUseType.CONSUME),
                    new ItemRequirement.StrictNbtStackRequirement(heldItem, ItemRequirement.ItemUseType.CONSUME)
                ));
            }
        }
        return new ItemRequirement(ItemRequirement.ItemUseType.CONSUME, mountStack);
    }
}
