package net.novatores.ohmega.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;

/**
 * This event is posted when an accessory is equipped
 * <p>
 * Cancelling only cancels overrides of {@link IAccessory#onEquip(Player, ItemStack, AccessoryContext)} and does not stop the accessory from being equipped;
 * Instead, to achieve such behaviour, use {@link AccessoryCanEquipEvent}
 */

public final class AccessoryEquipEvent extends Event implements ICancellableEvent {
    public final LivingEntity entity;
    public final ItemStack stack;
    public final AccessoryContext context;

    public AccessoryEquipEvent(LivingEntity entity, ItemStack stack, AccessoryContext context) {
        this.entity = entity;
        this.stack = stack;
        this.context = context;
    }
}
