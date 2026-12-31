package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#autoSyncTickInterval(ItemStack)}
 */
@FunctionalInterface
public interface AccessoryAutoSyncTickIntervalEvent {
    @NonNull Event<@NonNull AccessoryAutoSyncTickIntervalEvent> EVENT = EventFactory.createArrayBacked(AccessoryAutoSyncTickIntervalEvent.class,
        listeners -> (stack, returnValue) -> {
            for (@NonNull AccessoryAutoSyncTickIntervalEvent listener : listeners) {
                returnValue = listener.process(stack, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the worn accessory
     * @param original the value obtained via the original call to {@link IAccessory#autoSyncTickInterval(ItemStack)}
     * @return the new value to supply as the returned result
     */
    byte process(@NonNull ItemStack stack, byte original);
}
