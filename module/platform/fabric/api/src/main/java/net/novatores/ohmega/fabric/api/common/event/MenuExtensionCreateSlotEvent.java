package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#createSlot(int, int, int)}
 */
@FunctionalInterface
public interface MenuExtensionCreateSlotEvent {
    @NonNull Event<@NonNull MenuExtensionCreateSlotEvent> EVENT = EventFactory.createArrayBacked(MenuExtensionCreateSlotEvent.class,
        listeners -> (extension, index, x, y, returnValue) -> {
            for (@NonNull MenuExtensionCreateSlotEvent listener : listeners) {
                returnValue = listener.process(extension, index, x, y, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory menu extension
     * @param index the slot index, relative to the accessory extension
     * @param x (initial) x-coordinate of the slot
     * @param y (initial) y-coordinate of the slot
     * @param original the value obtained via the original call to {@link AccessoryMenuExtension#createSlot(int, int, int)}
     * @return the new value to supply as the returned result
     */
    @NonNull AccessorySlot process(@NonNull WrappedAccessoryMenuExtension<?> extension, int index, int x, int y, @NonNull AccessorySlot original);
}
