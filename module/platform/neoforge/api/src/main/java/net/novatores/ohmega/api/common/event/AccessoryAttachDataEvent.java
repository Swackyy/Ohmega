package net.novatores.ohmega.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;

public final class AccessoryAttachDataEvent extends Event {
    public final AccessoryData data;
    public final LivingEntity entity;

    public AccessoryAttachDataEvent(AccessoryData data, LivingEntity entity) {
        this.data = data;
        this.entity = entity;
    }
}
