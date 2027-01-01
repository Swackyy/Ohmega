package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#shouldPreferVanillaUse(ItemStack)}
 */
@FunctionalInterface
public interface AccessoryShouldPreferVanillaUseEvent {
    @NonNull Event<@NonNull AccessoryShouldPreferVanillaUseEvent> EVENT = EventFactory.createArrayBacked(AccessoryShouldPreferVanillaUseEvent.class,
        listeners -> (stack, returnValue) -> {
            for (@NonNull AccessoryShouldPreferVanillaUseEvent listener : listeners) {
                returnValue = listener.process(stack, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the worn accessory
     * @param original the value obtained via the original call to {@link IAccessory#shouldPreferVanillaUse(ItemStack)}
     * @return the new value to supply as the returned result
     */
    boolean process(@NonNull ItemStack stack, boolean original);
}
