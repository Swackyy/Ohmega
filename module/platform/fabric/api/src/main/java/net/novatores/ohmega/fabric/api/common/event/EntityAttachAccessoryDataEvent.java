package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryData#onAttach(LivingEntity)}
 */
@FunctionalInterface
public interface EntityAttachAccessoryDataEvent {
    @NonNull Event<@NonNull EntityAttachAccessoryDataEvent> EVENT = EventFactory.createArrayBacked(EntityAttachAccessoryDataEvent.class,
        listeners -> (data, entity) -> {
            for (@NonNull EntityAttachAccessoryDataEvent listener : listeners) {
                listener.process(data, entity);
            }
        }
    );

    /**
     * Event callback
     * @param data data that is undergoing attachment
     * @param entity the {@link LivingEntity} the data is being attached to
     */
    void process(@NonNull AccessoryData data, @NonNull LivingEntity entity);
}
