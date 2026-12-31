package net.novatores.ohmega.forge.api.client.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getSnapLines(WrappedAccessoryScreenExtension)}
 */
public record ScreenExtensionGetSnapLinesEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull SnapLine> snapLines)
        implements RecordEvent {
    public static final @NonNull EventBus<@NonNull ScreenExtensionGetSnapLinesEvent> BUS = EventBus.create(ScreenExtensionGetSnapLinesEvent.class);

    @ApiStatus.Internal
    public ScreenExtensionGetSnapLinesEvent {}
}
