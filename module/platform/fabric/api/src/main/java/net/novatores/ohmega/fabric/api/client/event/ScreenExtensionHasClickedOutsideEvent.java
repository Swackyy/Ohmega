package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#hasClickedOutside(double, double)}
 */
@FunctionalInterface
public interface ScreenExtensionHasClickedOutsideEvent {
    @NonNull Event<@NonNull ScreenExtensionHasClickedOutsideEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionHasClickedOutsideEvent.class,
        listeners -> (extension, mx, my, returnValue) -> {
            for (@NonNull ScreenExtensionHasClickedOutsideEvent listener : listeners) {
                returnValue = listener.process(extension, mx, my, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param mx mouse x relative to the extension
     * @param my mouse y relative to the extension
     * @param original the value obtained via the original call to {@link AccessoryScreenExtension#hasClickedOutside(double, double)}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original);
}
