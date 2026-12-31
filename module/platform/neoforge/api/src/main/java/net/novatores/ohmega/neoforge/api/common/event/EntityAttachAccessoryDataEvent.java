package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryData#onAttach(LivingEntity)}
 */
public final class EntityAttachAccessoryDataEvent extends Event {
    public final @NonNull AccessoryData data;
    public final @NonNull LivingEntity entity;

    @ApiStatus.Internal
    public EntityAttachAccessoryDataEvent(@NonNull AccessoryData data, @NonNull LivingEntity entity) {
        this.data = data;
        this.entity = entity;
    }
}
