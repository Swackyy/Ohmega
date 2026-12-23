package net.novatores.ohmega.api.client.renderer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Predicate;

/**
 * Holds data pertaining to accessory renderers (see {@link IAccessoryRenderer})
 */
public final class AccessoryRenderers {
    private static final @NonNull Map<Item, IAccessoryRenderer.Factory> RENDERERS = new IdentityHashMap<>();
    private static final @NonNull Map<Item, Predicate<EntityType<?>>> NO_RENDERS = new IdentityHashMap<>();

    private AccessoryRenderers() {}

    /**
     * Registers an {@link IAccessoryRenderer} for a given accessory {@link Item}
     * @param item the accessory item to bind the renderer to
     * @param factory renderer creation factory to apply later, usually a constructor reference
     */
    public static void register(@NonNull Item item, IAccessoryRenderer.@NonNull Factory factory) {
        RENDERERS.put(item, factory);
    }

    /**
     * Registers an item to be render preventing, meaning that when it is equipped, the equipper's {@link EntityModel} will not be rendered
     * @param item the accessory item to bind the renderer to
     * @param filter a way of filtering out certain entity types, by only returning {@code true}
     *               if an entity with that given {@link EntityType} will be affected and its rendering prevented
     * @return {@code true} if the prevention succeeded, {@code false} otherwise,
     * indicating a no-render with the same {@link Item} key has already been registered
     */
    public static boolean registerNoRender(@NonNull Item item, @NonNull Predicate<EntityType<?>> filter) {
        if (!NO_RENDERS.containsKey(item)) {
            NO_RENDERS.put(item, filter);
            return true;
        }

        return false;
    }

    /**
     * Registers an item to be render preventing, meaning that when it is equipped, the equipper's {@link EntityModel} will not be rendered.
     * Does not take in any filter as it will apply to every {@link EntityType}
     * @param item the accessory item to bind the renderer to
     * @return {@code true} if the prevention succeeded, {@code false} otherwise,
     * indicating a no-render with the same {@link Item} key has already been registered
     */
    public static boolean registerNoRender(@NonNull Item item) {
        return registerNoRender(item, _ -> true);
    }

    @ApiStatus.Internal
    public static IAccessoryRenderer.@Nullable Factory getFactory(@NonNull Item key) {
        return RENDERERS.get(key);
    }

    @ApiStatus.Internal
    public static boolean isNoRender(@NonNull Item key, @NonNull EntityType<?> type) {
        if (NO_RENDERS.containsKey(key)) {
            return NO_RENDERS.get(key).test(type);
        }

        return false;
    }
}
