package net.novatores.ohmega.forge.api.common.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#createSlot(int, int, int)}
 */
public final class MenuExtensionCreateSlotEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull MenuExtensionCreateSlotEvent> BUS = EventBus.create(MenuExtensionCreateSlotEvent.class);

    public final @NonNull WrappedAccessoryMenuExtension<?> extension;
    public final int index;
    public final int x;
    public final int y;
    public @NonNull AccessorySlot returnValue;

    @ApiStatus.Internal
    public MenuExtensionCreateSlotEvent(@NonNull WrappedAccessoryMenuExtension<?> extension, int index, int x, int y, @NonNull AccessorySlot original) {
        this.extension = extension;
        this.index = index;
        this.x = x;
        this.y = y;
        this.returnValue = original;
    }
}
