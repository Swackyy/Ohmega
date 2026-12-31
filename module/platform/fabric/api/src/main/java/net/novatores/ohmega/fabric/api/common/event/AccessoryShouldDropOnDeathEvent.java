package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#shouldDropOnDeath(ItemStack, LivingEntity)}
 */
@FunctionalInterface
public interface AccessoryShouldDropOnDeathEvent {
    @NonNull Event<@NonNull AccessoryShouldDropOnDeathEvent> EVENT = EventFactory.createArrayBacked(AccessoryShouldDropOnDeathEvent.class,
        listeners -> (stack, entity, returnValue) -> {
            for (@NonNull AccessoryShouldDropOnDeathEvent listener : listeners) {
                returnValue = listener.process(stack, entity, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the worn accessory
     * @param entity the {@link LivingEntity} wearing the accessory
     * @param original the value obtained via the original call to {@link IAccessory#shouldDropOnDeath(ItemStack, LivingEntity)}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original);
}
