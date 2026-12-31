package net.novatores.ohmega.forge.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getElementPosition()}
 */
public record ScreenExtensionGetElementPositionEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition position) implements
        RecordEvent {
    public static final @NonNull EventBus<@NonNull ScreenExtensionGetElementPositionEvent> BUS = EventBus.create(
            ScreenExtensionGetElementPositionEvent.class);

    @ApiStatus.Internal
    public ScreenExtensionGetElementPositionEvent {}
}
