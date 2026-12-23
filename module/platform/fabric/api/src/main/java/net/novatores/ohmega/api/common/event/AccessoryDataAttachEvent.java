package net.novatores.ohmega.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;

public interface AccessoryDataAttachEvent {
    Event<AccessoryDataAttachEvent> EVENT = EventFactory.createArrayBacked(AccessoryDataAttachEvent.class,
        listeners -> (data, entity) -> {
            for (AccessoryDataAttachEvent listener : listeners) {
                listener.process(data, entity);
            }
        }
    );

    void process(AccessoryData data, LivingEntity entity);
}
