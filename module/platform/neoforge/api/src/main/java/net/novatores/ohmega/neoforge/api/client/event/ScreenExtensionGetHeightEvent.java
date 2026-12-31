package net.novatores.ohmega.neoforge.api.client.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getHeight()}
 */
public final class ScreenExtensionGetHeightEvent extends Event {
    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public int returnValue;

    @ApiStatus.Internal
    public ScreenExtensionGetHeightEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
