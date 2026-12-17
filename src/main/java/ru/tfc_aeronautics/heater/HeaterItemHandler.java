package ru.tfc_aeronautics.heater;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

/**
 * {@link IItemHandler} wrapper that gates extraction on the item having
 * reached the heater's set {@code maxTemperature}. The fuel slot is not
 * extractable at all.
 *
 * <p>This intentionally does NOT use {@code IHeatView#canWork()} — that
 * fires as soon as the item is hot enough to hammer, well below the
 * target temperature, which made chutes pull items out halfway through
 * heating. Tying extraction to {@code maxTemperature} means the user
 * controls when the item is "done" via the knob, and a chute connected
 * on any face only fires when the heater's target is reached.
 *
 * <p>The class is public so that {@code ru.tfc_aeronautics.mixin.FunnelBlockEntityMixin}
 * can recognise a heater behind a funnel's inventory capability and ask it for
 * the whole batch at once instead of a single item.
 */
public class HeaterItemHandler implements IItemHandler {

    private final HeaterBlockEntity owner;
    private final ItemStackHandler inventory;

    public HeaterItemHandler(HeaterBlockEntity owner, ItemStackHandler inventory) {
        this.owner = owner;
        this.inventory = inventory;
    }

    @Override
    public int getSlots() {
        return inventory.getSlots();
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return inventory.getStackInSlot(slot);
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        return inventory.insertItem(slot, stack, simulate);
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (slot == HeaterBlockEntity.SLOT_FUEL) return ItemStack.EMPTY;
        if (slot >= HeaterBlockEntity.SLOT_ITEM_MIN && slot <= HeaterBlockEntity.SLOT_ITEM_MAX
            && !owner.isItemHot(slot)) {
            return ItemStack.EMPTY;
        }
        return inventory.extractItem(slot, amount, simulate);
    }

    @Override
    public int getSlotLimit(int slot) {
        return inventory.getSlotLimit(slot);
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return inventory.isItemValid(slot, stack);
    }
}
