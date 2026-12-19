package ru.tfc_aeronautics;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import ru.tfc_aeronautics.anvil.AnvilRegistration;
import ru.tfc_aeronautics.bracket.WoodenBracketRegistration;
import ru.tfc_aeronautics.burlap.BurlapRegistration;
import ru.tfc_aeronautics.chain.ChainConveyorRegistration;
import ru.tfc_aeronautics.ceramic.CeramicRegistration;
import ru.tfc_aeronautics.condenser_coil.CondenserCoilRegistration;
import ru.tfc_aeronautics.composite.CompositeRegistration;
import ru.tfc_aeronautics.crop.KokSagyzRegistration;
import ru.tfc_aeronautics.drill_head.DrillHeadRegistration;
import ru.tfc_aeronautics.fluid.FluidItems;
import ru.tfc_aeronautics.harvester_blade.HarvesterBladeRegistration;
import ru.tfc_aeronautics.heater.HeaterRegistration;
import ru.tfc_aeronautics.latex.LatexRegistration;
import ru.tfc_aeronautics.metal.TightSheetRegistration;
import ru.tfc_aeronautics.powder.MetalPowder;
import ru.tfc_aeronautics.powder.PowderRegistration;
import ru.tfc_aeronautics.redstone_plate.RedstonePlateRegistration;
import ru.tfc_aeronautics.resin.ResinRegistration;
import ru.tfc_aeronautics.rubber.RubberRegistration;
import ru.tfc_aeronautics.saw.SawBladeRegistration;
import ru.tfc_aeronautics.stamping_press.StampingPressRegistration;
import ru.tfc_aeronautics.welding_depot.WeldingDepotRegistration;
import ru.tfc_aeronautics.wheel.WoodenWheelRegistration;
import ru.tfc_aeronautics.wheelmount.SimpleWheelMountRegistration;
import ru.tfc_aeronautics.wrench.WrenchHeadRegistration;

/**
 * Single creative tab for the mod, exposing every item/block this mod adds.
 * Translation key: {@code itemGroup.tfc_aeronautics}.
 */
public final class CreativeTabs
{
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TFCAeronautics.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.tfc_aeronautics"))
            .icon(() -> new ItemStack(PowderRegistration.POWDERS.get(MetalPowder.NICKEL).get()))
            .displayItems((params, output) -> {
                PowderRegistration.POWDERS.values().forEach(p -> output.accept(p.get()));
                output.accept(CompositeRegistration.DRY_COMPOSITE.get());
                output.accept(CompositeRegistration.COMPOSITE.get());
                TightSheetRegistration.TIGHT_SHEETS.values().forEach(s -> output.accept(s.get()));
                output.accept(HeaterRegistration.HEATER_ITEM.get());
                output.accept(CondenserCoilRegistration.CONDENSER_COIL_ITEM.get());
                output.accept(StampingPressRegistration.STAMPING_PRESS_ITEM.get());
                AnvilRegistration.ANVIL_ITEMS.values().forEach(i -> output.accept(i.get()));
                output.accept(ResinRegistration.RESIN_CLUMP.get());
                output.accept(LatexRegistration.LATEX_CLUMP.get());
                output.accept(RubberRegistration.RUBBER.get());
                output.accept(BurlapRegistration.IMPREGNATED_BURLAP_CLOTH.get());
                output.accept(FluidItems.ROSIN_BUCKET.get());
                output.accept(ChainConveyorRegistration.CHAIN_CONVEYOR_ITEM.get());
                output.accept(SawBladeRegistration.SAW_BLADE.get());
                output.accept(HarvesterBladeRegistration.HARVESTER_BLADE.get());
                output.accept(DrillHeadRegistration.DRILL_HEAD.get());
                output.accept(WrenchHeadRegistration.WRENCH_HEAD.get());
                output.accept(RedstonePlateRegistration.REDSTONE_PLATE.get());
                WoodenBracketRegistration.BRACKETS.keySet().forEach(wood -> output.accept(WoodenBracketRegistration.BRACKET_ITEMS.get(wood).get()));
                WeldingDepotRegistration.DEPOT_ITEMS.values().forEach(i -> output.accept(i.get()));
                output.accept(CeramicRegistration.UNFIRED_BASIN.get());
                output.accept(KokSagyzRegistration.SEEDS.get());
                output.accept(KokSagyzRegistration.ROOTS.get());
                output.accept(KokSagyzRegistration.WILD_CROP_ITEM.get());
                WoodenWheelRegistration.WHEELS.keySet().forEach(wood -> output.accept(WoodenWheelRegistration.WHEELS.get(wood).get()));
                output.accept(SimpleWheelMountRegistration.SIMPLE_WHEEL_MOUNT_ITEM.get());
            })
            .build());

    private CreativeTabs() {}

    public static void register(IEventBus bus)
    {
        TABS.register(bus);
    }
}
