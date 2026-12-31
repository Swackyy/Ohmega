package net.novatores.ohmega.forge.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getHeight()}
 */
public final class ScreenExtensionGetHeightEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull ScreenExtensionGetHeightEvent> BUS = EventBus.create(ScreenExtensionGetHeightEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public int returnValue;

    @ApiStatus.Internal
    public ScreenExtensionGetHeightEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
