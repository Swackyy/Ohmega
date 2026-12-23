package net.novatores.ohmega.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionExtractEvent {
    public interface Post {
        Event<Post> EVENT = EventFactory.createArrayBacked(Post.class,
                listeners -> (gui, extension) -> {
                    for (Post listener : listeners) {
                        listener.process(gui, extension);
                    }
                }
        );

        void process(@NonNull GuiGraphicsExtractor gui, @NonNull AccessoryScreenExtension<?> extension);
    }

    public interface Pre {
        Event<Pre> EVENT = EventFactory.createArrayBacked(Pre.class,
            listeners -> (gui, extension) -> {
                for (Pre listener : listeners) {
                    if (listener.process(gui, extension)) {
                        return true;
                    }
                }

                return false;
            }
        );

        boolean process(@NonNull GuiGraphicsExtractor gui, @NonNull AccessoryScreenExtension<?> extension);
    }
}
