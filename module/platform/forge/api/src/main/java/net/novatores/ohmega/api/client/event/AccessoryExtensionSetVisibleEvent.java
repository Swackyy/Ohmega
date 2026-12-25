package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionSetVisibleEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionSetVisibleEvent> BUS = EventBus.create(AccessoryExtensionSetVisibleEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public boolean returnValue;

    public AccessoryExtensionSetVisibleEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
