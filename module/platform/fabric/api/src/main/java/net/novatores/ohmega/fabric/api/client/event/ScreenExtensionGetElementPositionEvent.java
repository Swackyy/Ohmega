package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import net.novatores.ohmega.api.common.util.struct.IntLazySavedValue;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getElementPosition()}
 */
@FunctionalInterface
public interface ScreenExtensionGetElementPositionEvent {
    @NonNull Event<@NonNull ScreenExtensionGetElementPositionEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionGetElementPositionEvent.class,
        listeners -> (extension, position) -> {
            for (@NonNull ScreenExtensionGetElementPositionEvent listener : listeners) {
                listener.process(extension, position);
            }
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param position the original position to be returned. Use the record getters, and {@link IntLazySavedValue#set(int)} to mutate
     */
    void process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition position);
}
