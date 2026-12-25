package net.novatores.ohmega.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public interface AccessoryExtensionGetWidthEvent {
    Event<AccessoryExtensionGetWidthEvent> EVENT = EventFactory.createArrayBacked(AccessoryExtensionGetWidthEvent.class,
        listeners -> (extension, returnValue) -> {
            for (AccessoryExtensionGetWidthEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    int process(@NonNull WrappedAccessoryScreenExtension<?> extension, int original);
}
