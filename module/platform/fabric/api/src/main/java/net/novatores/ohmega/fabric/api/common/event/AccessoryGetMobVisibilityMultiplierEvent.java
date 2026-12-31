package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Event that is invoked for each call to {@link IAccessory#getMobVisibilityMultiplier(ItemStack, Entity)}
 */
@FunctionalInterface
public interface AccessoryGetMobVisibilityMultiplierEvent {
    @NonNull Event<@NonNull AccessoryGetMobVisibilityMultiplierEvent> EVENT = EventFactory.createArrayBacked(AccessoryGetMobVisibilityMultiplierEvent.class,
        listeners -> (stack, targetingEntity, returnValue) -> {
            for (@NonNull AccessoryGetMobVisibilityMultiplierEvent listener : listeners) {
                returnValue = listener.process(stack, targetingEntity, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the worn accessory
     * @param targetingEntity the entity that is targeting the wearer
     * @param original the value obtained via the original call to {@link IAccessory#getMobVisibilityMultiplier(ItemStack, Entity)}
     * @return the new value to supply as the returned result
     */
    double process(@NonNull ItemStack stack, @Nullable Entity targetingEntity, double original);
}
