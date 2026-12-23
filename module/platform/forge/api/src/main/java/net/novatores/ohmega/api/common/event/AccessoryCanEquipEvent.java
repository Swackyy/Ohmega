package net.novatores.ohmega.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import org.jspecify.annotations.NonNull;

public final class AccessoryCanEquipEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryCanEquipEvent> BUS = EventBus.create(AccessoryCanEquipEvent.class);

    public final LivingEntity entity;
    public final ItemStack stack;
    public final AccessoryContext context;
    public boolean returnValue;

    public AccessoryCanEquipEvent(LivingEntity entity, ItemStack stack, AccessoryContext context, boolean original) {
        this.entity = entity;
        this.stack = stack;
        this.context = context;
        this.returnValue = original;
    }
}
