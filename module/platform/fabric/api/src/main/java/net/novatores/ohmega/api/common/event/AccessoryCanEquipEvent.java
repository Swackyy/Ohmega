package net.novatores.ohmega.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.AccessoryContext;

public interface AccessoryCanEquipEvent {
    Event<AccessoryCanEquipEvent> EVENT = EventFactory.createArrayBacked(AccessoryCanEquipEvent.class,
        listeners -> (entity, stack, context, returnValue) -> {
            for (AccessoryCanEquipEvent listener : listeners) {
                returnValue = listener.process(entity, stack, context, returnValue);
            }

            return returnValue;
        }
    );

    boolean process(LivingEntity entity, ItemStack stack, AccessoryContext context, boolean original);
}
