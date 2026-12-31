package net.novatores.ohmega.neoforge.api.client.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#hasClickedOutside(double, double)}
 */
public final class ScreenExtensionHasClickedOutsideEvent extends Event {
    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final double mx;
    public final double my;
    public boolean returnValue;

    @ApiStatus.Internal
    public ScreenExtensionHasClickedOutsideEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        this.extension = extension;
        this.mx = mx;
        this.my = my;
        this.returnValue = original;
    }
}
