package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#canEquip(ItemStack, LivingEntity, AccessoryContext)}
 */
@FunctionalInterface
public interface AccessoryCanEquipEvent {
    @NonNull Event<@NonNull AccessoryCanEquipEvent> EVENT = EventFactory.createArrayBacked(AccessoryCanEquipEvent.class,
        listeners -> (stack, entity, context, returnValue) -> {
            for (@NonNull AccessoryCanEquipEvent listener : listeners) {
                returnValue = listener.process(stack, entity, context, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the possibly to be equipped accessory
     * @param entity the {@link LivingEntity} attempting to equip the accessory
     * @param context information surrounding how the accessory may be equipped
     * @param original the value obtained via the original call to {@link IAccessory#canEquip(ItemStack, LivingEntity, AccessoryContext)}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original);
}
