package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getSnapLines(WrappedAccessoryScreenExtension)}
 */
@FunctionalInterface
public interface ScreenExtensionGetSnapLinesEvent {
    @NonNull Event<@NonNull ScreenExtensionGetSnapLinesEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionGetSnapLinesEvent.class,
        listeners -> (extension, snapLines) -> {
            for (@NonNull ScreenExtensionGetSnapLinesEvent listener : listeners) {
                listener.process(extension, snapLines);
            }
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param snapLines (mutable) {@link SnapLine} list reference to use as the return value
     */
    void process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull SnapLine> snapLines);
}
