package net.novatores.ohmega.forge.api.client.event;

import net.minecraft.client.renderer.Rect2i;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#getRects()}
 */
public record ScreenExtensionGetRectsEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull Rect2i> rects) implements
        RecordEvent {
    public static final @NonNull EventBus<@NonNull ScreenExtensionGetRectsEvent> BUS = EventBus.create(ScreenExtensionGetRectsEvent.class);

    @ApiStatus.Internal
    public ScreenExtensionGetRectsEvent {}
}
