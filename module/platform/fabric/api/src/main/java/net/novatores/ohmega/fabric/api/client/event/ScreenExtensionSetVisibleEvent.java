package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#setVisible(boolean)}
 */
@FunctionalInterface
public interface ScreenExtensionSetVisibleEvent {
    @NonNull Event<@NonNull ScreenExtensionSetVisibleEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionSetVisibleEvent.class,
        listeners -> (extension, returnValue) -> {
            for (@NonNull ScreenExtensionSetVisibleEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param original the original value to use and to set with
     * @return the new value to actually set with
     */
    boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);
}
