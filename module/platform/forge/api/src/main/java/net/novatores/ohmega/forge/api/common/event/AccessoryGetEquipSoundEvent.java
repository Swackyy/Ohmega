package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import net.novatores.ohmega.api.common.item.SoundData;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Event that is invoked for each call to {@link IAccessory#getEquipSound(ItemStack)}
 */
public final class AccessoryGetEquipSoundEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull AccessoryGetEquipSoundEvent> BUS = EventBus.create(AccessoryGetEquipSoundEvent.class);

    public final @NonNull ItemStack stack;
    public @Nullable SoundData returnValue;

    @ApiStatus.Internal
    public AccessoryGetEquipSoundEvent(@NonNull ItemStack stack, @Nullable SoundData original) {
        this.stack = stack;
        this.returnValue = original;
    }
}
