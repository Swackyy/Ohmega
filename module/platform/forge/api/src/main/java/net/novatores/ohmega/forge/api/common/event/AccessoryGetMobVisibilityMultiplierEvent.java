package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Event that is invoked for each call to {@link IAccessory#getMobVisibilityMultiplier(ItemStack, Entity)}
 */
public final class AccessoryGetMobVisibilityMultiplierEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull AccessoryGetMobVisibilityMultiplierEvent> BUS = EventBus.create(AccessoryGetMobVisibilityMultiplierEvent.class);

    public final @NonNull ItemStack stack;
    public final @Nullable Entity targetingEntity;
    public double returnValue;

    @ApiStatus.Internal
    public AccessoryGetMobVisibilityMultiplierEvent(@NonNull ItemStack stack, @Nullable Entity targetingEntity, double original) {
        this.stack = stack;
        this.targetingEntity = targetingEntity;
        this.returnValue = original;
    }
}
