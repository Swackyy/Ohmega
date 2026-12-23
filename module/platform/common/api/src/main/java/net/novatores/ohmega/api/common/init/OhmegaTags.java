package net.novatores.ohmega.api.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import org.jetbrains.annotations.ApiStatus;

import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * Dynamically creates tags matching each registered {@link AccessoryType}
 */
public final class OhmegaTags {
    private static Map<AccessoryType, TagKey<Item>> TAG_MAP = new IdentityHashMap<>();

    private OhmegaTags() {}

    @ApiStatus.Internal
    public static void refresh() {
        Collection<AccessoryType> types = AccessoryTypeManager.getTypes();
        Map<AccessoryType, TagKey<Item>> map = new IdentityHashMap<>(types.size());

        for (AccessoryType type : types) {
            map.put(type, get(type.getId()));
        }

        TAG_MAP = map;
    }

    /**
     * Get all the registered dynamic accessory type tags, mapped with their matching {@link AccessoryType} instance as the key
     * @return a map of {@link AccessoryType}s to their respective item {@link TagKey}
     */
    public static Map<AccessoryType, TagKey<Item>> getTags() {
        return TAG_MAP;
    }

    /**
     * Retrieve the item {@link TagKey} associated with a given accessory type
     * @param type accessory type to find the matching item tag key for
     * @return the matching item tag key for the provided accessory type
     * @apiNote Do not use this in data generation, it will return {@code null}
     */
    public static TagKey<Item> get(AccessoryType type) {
        return TAG_MAP.get(type);
    }

    /**
     * Constructs the item {@link TagKey} associated with a given accessory type
     * @param identifier accessory type identifier to construct the matching item tag key for
     * @return the matching item tag key for the provided accessory type
     * @apiNote Use this for data generation, it does not do any validation that the tag exists, but it is the easiest way
     */
    public static TagKey<Item> get(Identifier identifier) {
        return TagKey.create(Registries.ITEM, identifier.withPrefix("accessory_type_"));
    }
}
