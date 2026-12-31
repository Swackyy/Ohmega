package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import net.novatores.ohmega.api.common.item.SoundData;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Event that is invoked for each call to {@link IAccessory#getEquipSound(ItemStack)}
 */
@FunctionalInterface
public interface AccessoryGetEquipSoundEvent {
    @NonNull Event<@NonNull AccessoryGetEquipSoundEvent> EVENT = EventFactory.createArrayBacked(AccessoryGetEquipSoundEvent.class,
        listeners -> (stack, returnValue) -> {
            for (@NonNull AccessoryGetEquipSoundEvent listener : listeners) {
                returnValue = listener.process(stack, returnValue);
            }

            return returnValue;
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} of the to be worn accessory
     * @param original the value obtained via the original call to {@link IAccessory#getEquipSound(ItemStack)}
     * @return the new value to supply as the returned result
     */
    @Nullable SoundData process(@NonNull ItemStack stack, @Nullable SoundData original);
}
