package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#canEquip(ItemStack, LivingEntity, AccessoryContext)}
 */
public final class AccessoryCanEquipEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull AccessoryCanEquipEvent> BUS = EventBus.create(AccessoryCanEquipEvent.class);

    public final @NonNull ItemStack stack;
    public final @NonNull LivingEntity entity;
    public final @NonNull AccessoryContext context;
    public boolean returnValue;

    @ApiStatus.Internal
    public AccessoryCanEquipEvent(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        this.stack = stack;
        this.entity = entity;
        this.context = context;
        this.returnValue = original;
    }
}
