package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#areWidgetsVisible()}
 */
@FunctionalInterface
public interface ScreenExtensionAreWidgetsVisibleEvent {
    @NonNull Event<@NonNull ScreenExtensionAreWidgetsVisibleEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionAreWidgetsVisibleEvent.class,
        listeners -> (extension, returnValue) -> {
            for (@NonNull ScreenExtensionAreWidgetsVisibleEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param original the value obtained via the original call to {@link AccessoryScreenExtension#areWidgetsVisible()}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);
}
