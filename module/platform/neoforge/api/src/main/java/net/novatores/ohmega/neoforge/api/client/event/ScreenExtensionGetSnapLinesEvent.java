package net.novatores.ohmega.neoforge.api.client.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getSnapLines(WrappedAccessoryScreenExtension)}
 */
public final class ScreenExtensionGetSnapLinesEvent extends Event {
    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final @NonNull ArrayList<@NonNull SnapLine> snapLines;

    @ApiStatus.Internal
    public ScreenExtensionGetSnapLinesEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull SnapLine> snapLines) {
        this.extension = extension;
        this.snapLines = snapLines;
    }
}
