package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#preferInventoryTick(ItemStack)}
 */
@FunctionalInterface
public interface AccessoryPreferInventoryTickEvent {
    @NonNull Event<@NonNull AccessoryPreferInventoryTickEvent> EVENT = EventFactory.createArrayBacked(AccessoryPreferInventoryTickEvent.class,
        listeners -> (stack, returnValue) -> {
            for (@NonNull AccessoryPreferInventoryTickEvent listener : listeners) {
                returnValue = listener.process(stack, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the worn accessory
     * @param original the value obtained via the original call to {@link IAccessory#preferInventoryTick(ItemStack)}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull ItemStack stack, boolean original);
}
