package net.novatores.ohmega.neoforge.api.common.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#isVisible()}
 */
public final class MenuExtensionIsVisibleEvent extends Event {
    public final @NonNull WrappedAccessoryMenuExtension<?> extension;
    public boolean returnValue;

    @ApiStatus.Internal
    public MenuExtensionIsVisibleEvent(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
