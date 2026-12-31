package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getWidth()}
 */
@FunctionalInterface
public interface ScreenExtensionGetWidthEvent {
    @NonNull Event<@NonNull ScreenExtensionGetWidthEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionGetWidthEvent.class,
        listeners -> (extension, returnValue) -> {
            for (@NonNull ScreenExtensionGetWidthEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param original the original width value to return
     * @return the new width to use as the return value
     */
    int process(@NonNull WrappedAccessoryScreenExtension<?> extension, int original);
}
