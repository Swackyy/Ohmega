package net.novatores.ohmega.neoforge.api.client.event;

import net.minecraft.client.renderer.Rect2i;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getRects()}
 */
public final class ScreenExtensionGetRectsEvent extends Event {
    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final @NonNull ArrayList<@NonNull Rect2i> rects;

    @ApiStatus.Internal
    public ScreenExtensionGetRectsEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull Rect2i> rects) {
        this.extension = extension;
        this.rects = rects;
    }
}
