package net.novatores.ohmega.neoforge.api.client.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#isActive()}
 */
public final class ScreenExtensionIsActiveEvent extends Event {
    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public boolean returnValue;

    @ApiStatus.Internal
    public ScreenExtensionIsActiveEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
