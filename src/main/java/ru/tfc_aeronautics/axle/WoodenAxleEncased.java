package ru.tfc_aeronautics.axle;

import java.util.Locale;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/**
 * Casing state of a wooden TFC axle — stored directly in the block state so the block stays
 * {@code tfc:wood/axle/<wood>} (wood type, kinetic block entity, stress limit and loot intact).
 */
public final class WoodenAxleEncased {

    public enum Casing implements StringRepresentable {
        NONE, ANDESITE, BRASS;

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public static final EnumProperty<Casing> ENCASED = EnumProperty.create("encased", Casing.class);

    private WoodenAxleEncased() {}
}
