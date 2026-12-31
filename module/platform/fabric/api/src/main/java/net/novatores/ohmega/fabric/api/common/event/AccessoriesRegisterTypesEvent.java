package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Event that is invoked whenever accessory types are being (re-)gathered
 */
@FunctionalInterface
public interface AccessoriesRegisterTypesEvent {
    @NonNull Event<@NonNull AccessoriesRegisterTypesEvent> EVENT = EventFactory.createArrayBacked(AccessoriesRegisterTypesEvent.class,
        listeners -> builder -> {
            for (@NonNull AccessoriesRegisterTypesEvent listener : listeners) {
                listener.process(builder);
            }
        }
    );

    /**
     * Event callback
     * @param types a list to be merged to the main accessory type holder fields
     * @apiNote This cannot be used to remove previously, non-event-gathered accessory types from the manager
     */
    void process(@NonNull ArrayList<@NonNull AccessoryType> types);
}
