package net.novatores.ohmega.api.common.event;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;

public interface RegisterAccessoryTypesEvent {
    Event<RegisterAccessoryTypesEvent> EVENT = EventFactory.createArrayBacked(RegisterAccessoryTypesEvent.class,
        listeners -> builder -> {
            for (RegisterAccessoryTypesEvent listener : listeners) {
                listener.process(builder);
            }
        }
    );

    void process(ImmutableMap.Builder<Identifier, AccessoryType> builder);
}
