package net.novatores.ohmega.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.renderer.Rect2i;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

public interface AccessoryExtensionGetRectsEvent {
    Event<AccessoryExtensionGetRectsEvent> EVENT = EventFactory.createArrayBacked(AccessoryExtensionGetRectsEvent.class,
        listeners -> (extension, rects) -> {
            for (AccessoryExtensionGetRectsEvent listener : listeners) {
                listener.process(extension, rects);
            }
        }
    );

    void process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull Rect2i> rects);
}
