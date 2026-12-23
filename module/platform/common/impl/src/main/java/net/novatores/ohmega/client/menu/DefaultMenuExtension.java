package net.novatores.ohmega.client.menu;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.novatores.ohmega.api.client.config.HorizontalSide;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import org.jspecify.annotations.NonNull;

/**
 * Ohmega's default accessory menu extension implementation
 */
public final class DefaultMenuExtension extends AccessoryMenuExtension {
    public DefaultMenuExtension(@NonNull AbstractContainerMenu menu, @NonNull Player player) {
        super(menu, player);
    }

    @Override
    public void addSlots(@NonNull SlotAdder adder, @NonNull AccessoryData data) {
        OhmegaClientConfig.Data configData = OhmegaClientConfig.getData();
        int size = data.size();
        int maxRows = configData.maxRows().get();
        int columns = (int) Math.min(Math.ceil((double) size / maxRows), configData.maxColumns().get());
        int maxRenderedRows = configData.maxRenderedRows().get();
        int index = 0;
        int mostColumnSlots = Math.min(maxRows, size);

        for (int i = 0; i < columns; i++) {
            int x;

            if (configData.fillDirection().getObject() == HorizontalSide.LEFT) {
                x = 5 + 18 * (columns - i - 1);
            } else {
                x = 5 + 18 * i;
            }

            // todo: Scroll-bar
            if (maxRows > maxRenderedRows && size > maxRenderedRows) {
                x += 0;
            }

            for (int j = 0; j < maxRows && index < size; j++) {
                AccessorySlot slot = adder.add(index++, x, 5 + j * 18);
                int relativeRow = slot.getContainerSlot() % mostColumnSlots;

                slot.setActive(relativeRow >= 0 && relativeRow < maxRenderedRows);
            }
        }
    }
}
