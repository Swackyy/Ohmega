package net.novatores.ohmega.neoforge.api.common.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#createSlot(int, int, int)}
 */
public final class MenuExtensionCreateSlotEvent extends Event {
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
