package net.novatores.ohmega.forge.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#hasClickedOutside(double, double)}
 */
public final class ScreenExtensionHasClickedOutsideEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull ScreenExtensionHasClickedOutsideEvent> BUS = EventBus.create(
            ScreenExtensionHasClickedOutsideEvent.class);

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
