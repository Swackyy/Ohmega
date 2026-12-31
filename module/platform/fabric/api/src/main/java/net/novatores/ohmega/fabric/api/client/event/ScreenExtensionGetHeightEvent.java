package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getHeight()}
 */
@FunctionalInterface
public interface ScreenExtensionGetHeightEvent {
    @NonNull Event<@NonNull ScreenExtensionGetHeightEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionGetHeightEvent.class,
        listeners -> (extension, returnValue) -> {
            for (@NonNull ScreenExtensionGetHeightEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param original the original height value to return
     * @return the new height to use as the return value
     */
    int process(@NonNull WrappedAccessoryScreenExtension<?> extension, int original);
}
