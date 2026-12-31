package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#onEquip(ItemStack, LivingEntity, AccessoryContext)}
 */
@FunctionalInterface
public interface AccessoryOnEquipEvent {
    @NonNull Event<@NonNull AccessoryOnEquipEvent> EVENT = EventFactory.createArrayBacked(AccessoryOnEquipEvent.class,
        listeners -> (stack, entity, context) -> {
            for (@NonNull AccessoryOnEquipEvent listener : listeners) {
                if (listener.process(stack, entity, context)) {
                    return true;
                }
            }

            return false;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the equipping accessory
     * @param entity  the {@link LivingEntity} equipping the accessory
     * @param context information surrounding how the accessory was equipped
     * @return {@code true} if the original accessory's {@link IAccessory#onEquip(ItemStack, LivingEntity, AccessoryContext)} should not be called,
     * {@code false} to allow it to continue normally
     */
    boolean process(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context);
}
