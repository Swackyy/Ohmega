package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionIsActiveEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionIsActiveEvent> BUS = EventBus.create(AccessoryExtensionIsActiveEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public boolean returnValue;

    public AccessoryExtensionIsActiveEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
