package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#setVisible(boolean)}
 */
@FunctionalInterface
public interface MenuExtensionSetVisibleEvent {
    Event<MenuExtensionSetVisibleEvent> EVENT = EventFactory.createArrayBacked(MenuExtensionSetVisibleEvent.class,
        listeners -> (extension, returnValue) -> {
            for (MenuExtensionSetVisibleEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory menu extension
     * @param original the original value to use and to set with
     * @return the new value to actually set with
     */
    boolean process(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original);
}
