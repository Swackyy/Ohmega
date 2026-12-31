package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.renderer.Rect2i;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getRects()}
 */
@FunctionalInterface
public interface ScreenExtensionGetRectsEvent {
    @NonNull Event<@NonNull ScreenExtensionGetRectsEvent> EVENT = EventFactory.createArrayBacked(ScreenExtensionGetRectsEvent.class,
        listeners -> (extension, rects) -> {
            for (@NonNull ScreenExtensionGetRectsEvent listener : listeners) {
                listener.process(extension, rects);
            }
        }
    );

    /**
     * Event callback
     * @param extension current (wrapped) accessory screen extension
     * @param rects (mutable) {@link Rect2i} list reference to use as the return value
     */
    void process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull Rect2i> rects);
}
