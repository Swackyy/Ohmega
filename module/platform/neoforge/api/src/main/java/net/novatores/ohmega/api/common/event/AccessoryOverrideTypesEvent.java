package net.novatores.ohmega.api.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;

import java.util.Map;

public final class AccessoryOverrideTypesEvent extends Event implements IModBusEvent {
    private final Map<Item, BooleanObjectPair<AccessoryType>> map;

    public AccessoryOverrideTypesEvent(Map<Item, BooleanObjectPair<AccessoryType>> map) {
        this.map = map;
    }

    // If 'hard' is true, it will always override the type.
    // If 'hard' is false, it will only override the type if it does not already have one
    public void add(Item item, AccessoryType type, boolean hard) {
        map.put(item, BooleanObjectPair.of(hard, type));
    }
}
