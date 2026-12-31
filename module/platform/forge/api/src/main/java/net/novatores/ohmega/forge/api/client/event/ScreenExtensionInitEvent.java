package net.novatores.ohmega.forge.api.client.event;

import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}
 */
public sealed interface ScreenExtensionInitEvent {
    /**
     * Invoked just after each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}
     * @param extension current (wrapped) accessory screen extension
     * @param adder an abstracted helper to add widgets to the GUI
     */
    record Post(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) implements
            ScreenExtensionInitEvent, RecordEvent {
        public static final @NonNull EventBus<@NonNull Post> BUS = EventBus.create(Post.class);

        @ApiStatus.Internal
        public Post {}
    }

    /**
     * Invoked just before each call to {@link AccessoryScreenExtension#initExtension(AccessoryScreenExtension.WidgetAdder)}, and allows cancelling
     * @param extension current (wrapped) accessory screen extension
     * @param adder an abstracted helper to add widgets to the GUI
     */
    record Pre(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) implements
            ScreenExtensionInitEvent, RecordEvent, Cancellable {
        public static final @NonNull CancellableEventBus<@NonNull Pre> BUS = CancellableEventBus.create(Pre.class);

        @ApiStatus.Internal
        public Pre {}
    }
}
