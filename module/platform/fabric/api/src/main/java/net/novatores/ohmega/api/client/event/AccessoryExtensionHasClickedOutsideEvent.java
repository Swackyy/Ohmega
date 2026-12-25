package net.novatores.ohmega.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public interface AccessoryExtensionHasClickedOutsideEvent {
    Event<AccessoryExtensionHasClickedOutsideEvent> EVENT = EventFactory.createArrayBacked(AccessoryExtensionHasClickedOutsideEvent.class,
        listeners -> (extension, mx, my, returnValue) -> {
            for (AccessoryExtensionHasClickedOutsideEvent listener : listeners) {
                returnValue = listener.process(extension, mx, my, returnValue);
            }

            return returnValue;
        }
    );

    boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original);
}
