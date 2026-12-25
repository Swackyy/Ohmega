package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

public final class AccessoryExtensionHasClickedOutsideEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionHasClickedOutsideEvent> BUS = EventBus.create(AccessoryExtensionHasClickedOutsideEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final double mx;
    public final double my;
    public boolean returnValue;

    public AccessoryExtensionHasClickedOutsideEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        this.extension = extension;
        this.mx = mx;
        this.my = my;
        this.returnValue = original;
    }
}
