package net.novatores.ohmega.neoforge.api.common.event;

import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked whenever accessory types are being (re-)gathered
 * @apiNote This cannot be used to remove previously, non-event-gathered accessory types from the manager
 */
public final class AccessoriesRegisterTypesEvent extends Event {
    public final @NonNull ArrayList<@NonNull AccessoryType> types;

    @ApiStatus.Internal
    public AccessoriesRegisterTypesEvent(@NonNull ArrayList<@NonNull AccessoryType> types) {
        this.types = types;
    }
}
