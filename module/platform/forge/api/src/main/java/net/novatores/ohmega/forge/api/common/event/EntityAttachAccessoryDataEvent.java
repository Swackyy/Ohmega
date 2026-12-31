package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryData#onAttach(LivingEntity)}
 * @param data data that is undergoing attachment
 * @param entity the {@link LivingEntity} the data is being attached to
 */
public record EntityAttachAccessoryDataEvent(@NonNull AccessoryData data, @NonNull LivingEntity entity) implements RecordEvent {
    public static final @NonNull EventBus<@NonNull EntityAttachAccessoryDataEvent> BUS = EventBus.create(EntityAttachAccessoryDataEvent.class);

    @ApiStatus.Internal
    public EntityAttachAccessoryDataEvent {}
}
