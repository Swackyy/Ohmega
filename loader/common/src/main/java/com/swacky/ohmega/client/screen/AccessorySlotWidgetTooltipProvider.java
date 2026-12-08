package com.swacky.ohmega.client.screen;

import com.swacky.ohmega.common.accessorytype.AccessoryType;
import com.swacky.ohmega.common.inv.AccessorySlot;
import com.swacky.ohmega.config.OhmegaConfig;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public final class AccessorySlotWidgetTooltipProvider implements SlotWidget.TooltipProvider {
    private final SlotWidget.TooltipProvider filledProvider;

    public AccessorySlotWidgetTooltipProvider(SlotWidget.TooltipProvider filledProvider) {
        this.filledProvider = filledProvider;
    }

    @Override
    public @NonNull Tooltip forFilledSlot(@NonNull Slot slot, @NonNull ItemStack stack) {
        return filledProvider.forFilledSlot(slot, stack);
    }

    @Override
    public @Nullable Tooltip forEmptySlot(@NonNull Slot slot) {
        if (slot instanceof AccessorySlot accessorySlot) {
            AccessoryType type = accessorySlot.getType();

            if (OhmegaConfig.Client.showHoverTooltip() && type.displayHoverText()) {
                return Tooltip.create(type.getTranslation());
            }

            return null;
        }

        throw new IllegalArgumentException("Slot is not an instance of " + AccessorySlot.class.getSimpleName());
    }
}
