package net.novatores.ohmega.fabric.api.client.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}
 */
public final class ScreenExtensionInitEvent {
    /**
     * Invoked just after each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}
     */
    @FunctionalInterface
    public interface Post {
        Event<Post> EVENT = EventFactory.createArrayBacked(Post.class,
                listeners -> (extension, adder) -> {
                    for (Post listener : listeners) {
                        listener.process(extension, adder);
                    }
                }
        );

        /**
         * Event callback
         * @param extension current (wrapped) accessory screen extension
         * @param adder an abstracted helper to add widgets to the GUI
         */
        void process(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);
    }

    /**
     * Invoked just before each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}, and allows cancelling
     */
    @FunctionalInterface
    public interface Pre {
        @NonNull Event<@NonNull Pre> EVENT = EventFactory.createArrayBacked(Pre.class,
            listeners -> (extension, adder) -> {
                for (@NonNull Pre listener : listeners) {
                    if (listener.process(extension, adder)) {
                        return true;
                    }
                }

                return false;
            }
        );

        /**
         * Event callback
         * @param extension current (wrapped) accessory screen extension
         * @param adder an abstracted helper to add widgets to the GUI
         * @return {@code true} if the original extension's {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}
         * should not be called, {@code true} to allow it to continue normally
         */
        boolean process(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);
    }
}
