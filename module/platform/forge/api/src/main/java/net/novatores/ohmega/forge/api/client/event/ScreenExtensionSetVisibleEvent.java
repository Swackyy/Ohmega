package net.novatores.ohmega.forge.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#setVisible(boolean)}
 */
public final class ScreenExtensionSetVisibleEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull ScreenExtensionSetVisibleEvent> BUS = EventBus.create(ScreenExtensionSetVisibleEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public boolean returnValue;

    @ApiStatus.Internal
    public ScreenExtensionSetVisibleEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
