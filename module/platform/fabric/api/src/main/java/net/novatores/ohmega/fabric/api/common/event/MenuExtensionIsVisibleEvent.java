package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#isVisible()}
 */
@FunctionalInterface
public interface MenuExtensionIsVisibleEvent {
    @NonNull Event<@NonNull MenuExtensionIsVisibleEvent> EVENT = EventFactory.createArrayBacked(MenuExtensionIsVisibleEvent.class,
        listeners -> (extension, returnValue) -> {
            for (@NonNull MenuExtensionIsVisibleEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory menu extension
     * @param original the value obtained via the original call to {@link AccessoryMenuExtension#isVisible()}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original);
}
