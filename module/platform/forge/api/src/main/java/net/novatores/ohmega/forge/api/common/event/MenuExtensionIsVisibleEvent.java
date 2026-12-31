package net.novatores.ohmega.forge.api.common.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#isVisible()}
 */
public final class MenuExtensionIsVisibleEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull MenuExtensionIsVisibleEvent> BUS = EventBus.create(MenuExtensionIsVisibleEvent.class);

    public final @NonNull WrappedAccessoryMenuExtension<?> extension;
    public boolean returnValue;

    @ApiStatus.Internal
    public MenuExtensionIsVisibleEvent(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        this.extension = extension;
        this.returnValue = original;
    }
}
