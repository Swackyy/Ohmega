package net.novatores.ohmega.forge.api.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.fml.event.IModBusEvent;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.Map;

/**
 * Event that allows manipulating the effective accessory types for items by overriding them
 * @param map a map of {@link Item}s to their overrides.
 *            The boolean part of the pairing represents a hard/soft state of overriding, corresponding to this behaviour:
 *            <ul>
 *                <li>
 *                    {@code true}: the type will always be overridden
 *                </li>
 *                <li>
 *                    {@code false}: the type will only be overridden given that the {@link Item} key is not already associated with an accessory type
 *                </li>
 *            </ul>
 */
public record AccessoriesOverrideTypesEvent(@NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> map) implements IModBusEvent,
        RecordEvent {
    @ApiStatus.Internal
    public AccessoriesOverrideTypesEvent {}
}
