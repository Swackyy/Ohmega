package net.novatores.ohmega.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

public final class AccessoryExtensionGetSnapLinesEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionGetSnapLinesEvent> BUS = EventBus.create(AccessoryExtensionGetSnapLinesEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final @NonNull ArrayList<@NonNull SnapLine> snapLines;

    public AccessoryExtensionGetSnapLinesEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull SnapLine> snapLines) {
        this.extension = extension;
        this.snapLines = snapLines;
    }
}
