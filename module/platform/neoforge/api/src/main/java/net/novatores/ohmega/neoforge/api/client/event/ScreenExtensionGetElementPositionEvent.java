package net.novatores.ohmega.neoforge.api.client.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getElementPosition()}
 */
public final class ScreenExtensionGetElementPositionEvent extends Event {
    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final @NonNull LazyPosition position;

    @ApiStatus.Internal
    public ScreenExtensionGetElementPositionEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition position) {
        this.extension = extension;
        this.position = position;
    }
}
