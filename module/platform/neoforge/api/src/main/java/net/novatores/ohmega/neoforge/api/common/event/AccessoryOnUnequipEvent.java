package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#onUnequip(ItemStack, LivingEntity, AccessoryContext)}
 */
public final class AccessoryOnUnequipEvent extends Event implements ICancellableEvent {
    public final @NonNull ItemStack stack;
    public final @NonNull LivingEntity entity;
    public final @NonNull AccessoryContext context;

    @ApiStatus.Internal
    public AccessoryOnUnequipEvent(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull  AccessoryContext context) {
        this.stack = stack;
        this.entity = entity;
        this.context = context;
    }
}
