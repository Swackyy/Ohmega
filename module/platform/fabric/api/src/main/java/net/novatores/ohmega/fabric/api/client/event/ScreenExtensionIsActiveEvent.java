package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#isActive()}
 */
@FunctionalInterface
public interface ScreenExtensionIsActiveEvent {
    @NonNull Event<@NonNull ScreenExtensionIsActiveEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionIsActiveEvent.class,
        listeners -> (extension, returnValue) -> {
            for (@NonNull ScreenExtensionIsActiveEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param original the value obtained by the original call to {@link AccessoryScreenExtension#isActive()}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);
}
