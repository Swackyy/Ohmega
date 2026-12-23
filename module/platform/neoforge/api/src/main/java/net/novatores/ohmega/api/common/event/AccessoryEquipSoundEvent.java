package net.novatores.ohmega.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.item.SoundData;

public final class AccessoryEquipSoundEvent extends Event {
    public final ItemStack stack;
    public SoundData returnValue;

    public AccessoryEquipSoundEvent(ItemStack stack, SoundData original) {
        this.stack = stack;
        this.returnValue = original;
    }
}
