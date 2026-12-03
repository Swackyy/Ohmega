package com.swacky.ohmega.client.menu;

import com.swacky.ohmega.api.client.config.FillDirection;
import com.swacky.ohmega.api.client.config.OhmegaClientConfig;
import com.swacky.ohmega.api.common.dataattachment.AccessoryData;
import com.swacky.ohmega.api.common.menu.AccessoryMenuExtension;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jspecify.annotations.NonNull;

/**
 * Ohmega's default accessory menu extension implementation
 */
public final class DefaultMenuExtension extends AccessoryMenuExtension {
    public DefaultMenuExtension(@NonNull AbstractContainerMenu menu, @NonNull Player owner) {
        super(menu, owner);
    }

    @Override
    public void addSlots(@NonNull SlotAdder adder, @NonNull AccessoryData data) {
        OhmegaClientConfig.Data configData = OhmegaClientConfig.getData();
        int renderSlots = Math.min(configData.maxColumnSlots().get(), configData.maxColumnRenderSlots().get());
        int size = data.size();
        int renderColumns = (int) Math.min(Math.ceil((double) size / renderSlots), configData.maxColumns().get());
        int index = 0;
        int slotsAvailable = Math.min(renderColumns * renderSlots, size);

        for (int i = 0; i < renderColumns; i++) {
            int x;

            if (configData.fillDirection().getObject() == FillDirection.LEFT) {
                x = 5 + 18 * (renderColumns - i - 1);
            } else {
                x = 5 + 18 * i;
            }

            for (int j = 0; j < renderSlots && index < slotsAvailable; j++) {
                adder.add(index++, x, 5 + j * 18);
            }
        }
    }
}
