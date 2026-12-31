package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for every call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}
 */
public final class AccessoryRendererSubmitEvent {
    /**
     * Invoked just after each call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}
     */
    @FunctionalInterface
    public interface Post {
        @NonNull Event<@NonNull Post> EVENT = EventFactory.createArrayBacked(Post.class,
                listeners -> (renderer, context) -> {
                    for (@NonNull Post listener : listeners) {
                        listener.process(renderer, context);
                    }
                }
        );

        /**
         * Event callback
         * @param renderer current renderer instance that has just been submitted
         * @param context bundled contextual wrapper instance that contains useful fields and helpers
         */
        void process(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context);
    }

    /**
     * Invoked just before each call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}, and allows cancelling
     */
    @FunctionalInterface
    public interface Pre {
        @NonNull Event<@NonNull Pre> EVENT = EventFactory.createArrayBacked(Pre.class,
            listeners -> (renderer, context) -> {
                for (@NonNull Pre listener : listeners) {
                    if (listener.process(renderer, context)) {
                        return true;
                    }
                }

                return false;
            }
        );

        /**
         * Event callback
         * @param renderer current candidate for rendering
         * @param context bundled contextual wrapper instance that contains useful fields and helpers
         * @return {@code true} to cancel the rendering of the current candidate renderer, {@code false} to allow it to proceed normally
         */
        boolean process(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context);
    }
}
