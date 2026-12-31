package net.novatores.ohmega.neoforge.api.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.Map;

/**
 * Event that allows manipulating the effective accessory types for items by overriding them
 */
public final class AccessoriesOverrideTypesEvent extends Event implements IModBusEvent {
    public final @NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> map;

    @ApiStatus.Internal
    public AccessoriesOverrideTypesEvent(@NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> map) {
        this.map = map;
    }
}
