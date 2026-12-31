package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#canUnequip(ItemStack, LivingEntity, AccessoryContext)}
 */
public final class AccessoryCanUnequipEvent extends Event {
    public final @NonNull ItemStack stack;
    public final @NonNull LivingEntity entity;
    public final @NonNull AccessoryContext context;
    public boolean returnValue;

    @ApiStatus.Internal
    public AccessoryCanUnequipEvent(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        this.entity = entity;
        this.stack = stack;
        this.context = context;
        this.returnValue = original;
    }
}
