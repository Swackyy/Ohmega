package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#compatibleWith(ItemStack, ItemStack)}
 */
@FunctionalInterface
public interface AccessoryCompatibleWithEvent {
    @NonNull Event<@NonNull AccessoryCompatibleWithEvent> EVENT = EventFactory.createArrayBacked(AccessoryCompatibleWithEvent.class,
        listeners -> (stack, other, returnValue) -> {
            for (@NonNull AccessoryCompatibleWithEvent listener : listeners) {
                returnValue = listener.process(stack, other, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the accessory to test with
     * @param other the {@link ItemStack} of another accessory to test against
     * @param original the value obtained via the original call to {@link IAccessory#compatibleWith(ItemStack, ItemStack)}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull ItemStack stack, @NonNull ItemStack other, boolean original);
}
