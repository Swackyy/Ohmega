package net.novatores.ohmega.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.SoundData;

public interface AccessoryEquipSoundEvent {
    Event<AccessoryEquipSoundEvent> EVENT = EventFactory.createArrayBacked(AccessoryEquipSoundEvent.class,
        listeners -> (stack, returnValue) -> {
            for (AccessoryEquipSoundEvent listener : listeners) {
                returnValue = listener.process(stack, returnValue);
            }

            return returnValue;
        }
    );

    SoundData process(ItemStack stack, SoundData original);
}
