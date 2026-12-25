package net.novatores.ohmega.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public interface AccessoryExtensionIsActiveEvent {
    Event<AccessoryExtensionIsActiveEvent> EVENT = EventFactory.createArrayBacked(AccessoryExtensionIsActiveEvent.class,
        listeners -> (extension, returnValue) -> {
            for (AccessoryExtensionIsActiveEvent listener : listeners) {
                returnValue = listener.process(extension, returnValue);
            }

            return returnValue;
        }
    );

    boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);
}
