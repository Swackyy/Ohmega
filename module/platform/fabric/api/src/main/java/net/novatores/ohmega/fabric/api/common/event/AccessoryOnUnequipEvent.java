package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#onUnequip(ItemStack, LivingEntity, AccessoryContext)}
 */
@FunctionalInterface
public interface AccessoryOnUnequipEvent {
    @NonNull Event<@NonNull AccessoryOnUnequipEvent> EVENT = EventFactory.createArrayBacked(AccessoryOnUnequipEvent.class,
        listeners -> (stack, entity, context) -> {
            for (@NonNull AccessoryOnUnequipEvent listener : listeners) {
                if (listener.process(stack, entity, context)) {
                    return true;
                }
            }

            return false;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the un-equipping accessory
     * @param entity  the {@link LivingEntity} un-equipping the accessory
     * @param context information surrounding how the accessory was un-equipped
     * @return {@code true} if the original accessory's {@link IAccessory#onUnequip(ItemStack, LivingEntity, AccessoryContext)} should not be called,
     * {@code false} to allow it to continue normally
     */
    boolean process(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context);
}
