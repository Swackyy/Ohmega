package net.novatores.ohmega.neoforge.api.client.event;

import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}
 */
public abstract sealed class ScreenExtensionInitEvent extends Event {
    public final @NonNull AccessoryScreenExtension<?> extension;
    public final AccessoryScreenExtension.@NonNull WidgetAdder adder;

    public ScreenExtensionInitEvent(@NonNull AccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        this.extension = extension;
        this.adder = adder;
    }

    /**
     * Invoked just after each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}
     */
    public static final class Post extends ScreenExtensionInitEvent {
        public Post(@NonNull AccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
            super(extension, adder);
        }
    }

    /**
     * Invoked just before each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}, and allows cancelling
     */
    public static final class Pre extends ScreenExtensionInitEvent implements ICancellableEvent {
        public Pre(@NonNull AccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
            super(extension, adder);
        }
    }
}
