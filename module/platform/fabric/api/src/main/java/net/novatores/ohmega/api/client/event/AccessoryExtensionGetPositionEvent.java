package net.novatores.ohmega.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public interface AccessoryExtensionGetPositionEvent {
    Event<AccessoryExtensionGetPositionEvent> EVENT = EventFactory.createArrayBacked(AccessoryExtensionGetPositionEvent.class,
        listeners -> (extension, position) -> {
            for (AccessoryExtensionGetPositionEvent listener : listeners) {
                listener.process(extension, position);
            }
        }
    );

    void process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition position);
}
