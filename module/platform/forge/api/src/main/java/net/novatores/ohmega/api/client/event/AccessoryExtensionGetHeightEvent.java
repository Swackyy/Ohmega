package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionGetHeightEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionGetHeightEvent> BUS = EventBus.create(AccessoryExtensionGetHeightEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public int returnValue;

    public AccessoryExtensionGetHeightEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
