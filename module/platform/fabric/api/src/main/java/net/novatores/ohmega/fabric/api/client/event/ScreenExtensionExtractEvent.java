package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}
 */
public final class ScreenExtensionExtractEvent {
    /**
     * Invoked just after each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}
     */
    @FunctionalInterface
    public interface Post {
        @NonNull Event<@NonNull Post> EVENT = EventFactory.createArrayBacked(Post.class,
                listeners -> (extension, gui, mx, my, partialTicks) -> {
                    for (@NonNull Post listener : listeners) {
                        listener.process(extension, gui, mx, my, partialTicks);
                    }
                }
        );

        /**
         * Event callback
         * @param extension current (wrapped) accessory screen extension
         * @param gui bundled graphics extractor instance
         * @param mx mouse x
         * @param my mouse y
         * @param partialTicks I do not know the origin of this parameter, what it means nor what it may be useful for
         */
        void process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks);
    }

    /**
     * Invoked just before each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}, and allows cancelling
     */
    @FunctionalInterface
    public interface Pre {
        Event<Pre> EVENT = EventFactory.createArrayBacked(Pre.class,
            listeners -> (extension, gui, mx, my, partialTicks) -> {
                for (Pre listener : listeners) {
                    if (listener.process(extension, gui, mx, my, partialTicks)) {
                        return true;
                    }
                }

                return false;
            }
        );

        /**
         * Event callback
         * @param extension current (wrapped) accessory screen extension
         * @param gui bundled graphics extractor instance
         * @param mx mouse x
         * @param my mouse y
         * @param partialTicks I do not know the origin of this parameter, what it means nor what it may be useful for
         * @return {@code true} if the original extension's {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}
         * should not be called, {@code false} to allow it to continue normally
         */
        boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks);
    }
}
