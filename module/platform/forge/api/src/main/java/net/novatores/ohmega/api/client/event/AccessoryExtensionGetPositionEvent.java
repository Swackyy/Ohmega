package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionGetPositionEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionGetPositionEvent> BUS = EventBus.create(AccessoryExtensionGetPositionEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final @NonNull LazyPosition position;

    public AccessoryExtensionGetPositionEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition position) {
        this.extension = extension;
        this.position = position;
    }
}
