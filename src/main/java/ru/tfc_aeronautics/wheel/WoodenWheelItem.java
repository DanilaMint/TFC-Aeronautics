package ru.tfc_aeronautics.wheel;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import dev.ryanhcode.offroad.content.items.tire.TireItem;

/**
 * A wooden wheel for the Create Offroad <b>wheel mount</b>.
 *
 * <p>The item carries offroad's {@code offroad:tire} data component, so the mount
 * accepts it exactly like a rubber tire — the wheel is installed on the front face of
 * the mount and rendered through the same code path.
 *
 * <p>The drawback is wear: a wooden wheel has durability and wears out while the
 * vehicle rolls. The wear is applied server-side by
 * {@link ru.tfc_aeronautics.mixin.WheelMountBlockEntityMixin}, which measures how far
 * the wheel rolled and adds damage to the mounted stack. When the damage reaches the
 * maximum the wheel breaks and disappears from the mount.
 */
public class WoodenWheelItem extends TireItem {

    /** How many damage points the wheel survives. */
    public static final int DURABILITY = 256;

    /** Wheel radius in blocks — the same as the vanilla {@code offroad:tire}. */
    public static final float RADIUS = 15.5f / 16.0f;

    /** How many blocks of rolling cost one damage point (~5120 blocks in total). */
    public static final double BLOCKS_PER_DAMAGE = 20.0;

    /** Sudden velocity change (m/s per physics substep) above which a bump counts as a collision. */
    public static final double COLLISION_IMPACT_THRESHOLD = 2.0;

    /** Equivalent blocks of rolling wear per m/s of collision impact (also scaled by the wear multiplier). */
    public static final double COLLISION_BLOCKS_PER_SPEED = 4.0;

    public WoodenWheelItem(final Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.tfc_aeronautics.wood.wheel.tooltip")
            .withStyle(ChatFormatting.GRAY));
    }
}
