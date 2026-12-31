package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#onUnequip(ItemStack, LivingEntity, AccessoryContext)}
 * @param stack the {@link ItemStack} of the un-equipping accessory
 * @param entity  the {@link LivingEntity} un-equipping the accessory
 * @param context information surrounding how the accessory was un-equipped
 */
public record AccessoryOnUnequipEvent(@NonNull ItemStack stack, @NonNull LivingEntity entity,@NonNull  AccessoryContext context) implements RecordEvent,
        Cancellable {
    public static final @NonNull CancellableEventBus<@NonNull AccessoryOnUnequipEvent> BUS = CancellableEventBus.create(AccessoryOnUnequipEvent.class);

    @ApiStatus.Internal
    public AccessoryOnUnequipEvent {}
}
