package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionGetWidthEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionGetWidthEvent> BUS = EventBus.create(AccessoryExtensionGetWidthEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public int returnValue;

    public AccessoryExtensionGetWidthEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
