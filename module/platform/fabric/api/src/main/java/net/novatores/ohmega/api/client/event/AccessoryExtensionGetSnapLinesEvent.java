package net.novatores.ohmega.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

public interface AccessoryExtensionGetSnapLinesEvent {
    Event<AccessoryExtensionGetSnapLinesEvent> EVENT = EventFactory.createArrayBacked(AccessoryExtensionGetSnapLinesEvent.class,
        listeners -> (extension, snapLines) -> {
            for (AccessoryExtensionGetSnapLinesEvent listener : listeners) {
                listener.process(extension, snapLines);
            }
        }
    );

    void process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull SnapLine> snapLines);
}
