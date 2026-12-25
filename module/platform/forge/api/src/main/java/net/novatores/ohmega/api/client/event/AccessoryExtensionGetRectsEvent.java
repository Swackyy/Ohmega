package net.novatores.ohmega.api.client.event;

import net.minecraft.client.renderer.Rect2i;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

public final class AccessoryExtensionGetRectsEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryExtensionGetRectsEvent> BUS = EventBus.create(AccessoryExtensionGetRectsEvent.class);

    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final @NonNull ArrayList<@NonNull Rect2i> rects;

    public AccessoryExtensionGetRectsEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull Rect2i> rects) {
        this.extension = extension;
        this.rects = rects;
    }
}
