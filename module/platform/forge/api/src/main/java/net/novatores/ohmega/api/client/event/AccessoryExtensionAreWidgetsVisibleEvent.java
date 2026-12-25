package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionAreWidgetsVisibleEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionAreWidgetsVisibleEvent> BUS = EventBus.create(AccessoryExtensionAreWidgetsVisibleEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public boolean returnValue;

    public AccessoryExtensionAreWidgetsVisibleEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
