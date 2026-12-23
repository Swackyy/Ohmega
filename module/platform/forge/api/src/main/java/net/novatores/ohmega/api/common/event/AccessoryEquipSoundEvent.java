package net.novatores.ohmega.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.SoundData;
import org.jspecify.annotations.NonNull;

public final class AccessoryEquipSoundEvent extends MutableEvent {
    public static final EventBus<@NonNull AccessoryEquipSoundEvent> BUS = EventBus.create(AccessoryEquipSoundEvent.class);

    public final ItemStack stack;
    public SoundData returnValue;

    public AccessoryEquipSoundEvent(ItemStack stack, SoundData original) {
        this.stack = stack;
        this.returnValue = original;
    }
}
