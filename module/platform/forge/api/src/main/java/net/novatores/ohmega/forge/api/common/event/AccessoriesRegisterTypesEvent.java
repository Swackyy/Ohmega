package net.novatores.ohmega.forge.api.common.event;

import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked whenever accessory types are being (re-)gathered
 * @param types a list to be merged to the main accessory type holder fields
 * @apiNote This cannot be used to remove previously, non-event-gathered accessory types from the manager
 */
public record AccessoriesRegisterTypesEvent(@NonNull ArrayList<@NonNull AccessoryType> types) implements RecordEvent {
    public static final @NonNull EventBus<@NonNull AccessoriesRegisterTypesEvent> BUS = EventBus.create(AccessoriesRegisterTypesEvent.class);

    @ApiStatus.Internal
    public AccessoriesRegisterTypesEvent {}
}
