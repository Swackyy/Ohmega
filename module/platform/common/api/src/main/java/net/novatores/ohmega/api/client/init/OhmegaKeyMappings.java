package net.novatores.ohmega.api.client.init;

import com.google.common.collect.ImmutableSet;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds and dynamically registers accessory slot key-mappings, as well as common, {@code static} other key-mappings used by Ohmega
 */
public final class OhmegaKeyMappings {
    private static final @NonNull Service IMPL = OhmegaClient.loadService(Service.class);

    private OhmegaKeyMappings() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    @ApiStatus.Internal
    public static boolean isInstance(@NonNull KeyMapping other) {
        return IMPL.isInstance(other);
    }

    public static final KeyMapping.@NonNull Category CATEGORY_MAIN = KeyMapping.Category.register(Ohmega.id("main"));
    public static final KeyMapping.@NonNull Category CATEGORY_ACCESSORY_TYPES = KeyMapping.Category.register(Ohmega.id("accessory_types"));

    public static final @NonNull KeyMapping EDIT_MAGNETICS = key("edit_magnetics", GLFW.GLFW_KEY_LEFT_CONTROL);
    public static final @NonNull KeyMapping EDIT_NUDGE_DOWN = key("edit_nudge_down", GLFW.GLFW_KEY_DOWN);
    public static final @NonNull KeyMapping EDIT_NUDGE_LEFT = key("edit_nudge_left", GLFW.GLFW_KEY_LEFT);
    public static final @NonNull KeyMapping EDIT_NUDGE_RIGHT = key("edit_nudge_right", GLFW.GLFW_KEY_RIGHT);
    public static final @NonNull KeyMapping EDIT_NUDGE_UP = key("edit_nudge_up", GLFW.GLFW_KEY_UP);
    public static final @NonNull KeyMapping EDIT_REDO = key("edit_redo", GLFW.GLFW_KEY_Y);
    public static final @NonNull KeyMapping EDIT_SHOW_LINES = key("edit_show_lines", GLFW.GLFW_KEY_LEFT_SHIFT);
    public static final @NonNull KeyMapping EDIT_UNDO = key("edit_undo", GLFW.GLFW_KEY_Z);
    public static final @NonNull KeyMapping OPEN_ACCESSORY_INVENTORY = key("open_accessory_inventory", GLFW.GLFW_KEY_UNKNOWN);
    public static final @NonNull KeyMapping OPEN_EDIT_UI = key("open_edit_ui", GLFW.GLFW_KEY_LEFT_BRACKET);

    private static @NonNull Map<@NonNull AccessoryType, @NonNull ArrayList<@NonNull KeyMapping>> mappedSlotMappings = Map.of();
    private static @NonNull List<@NonNull KeyMapping> orderedSlotMappings = List.of();

    private static KeyMapping key(String key, int defaultKey) {
        return new KeyMapping("key." + Ohmega.MODID + '.' + key, InputConstants.Type.KEYSYM, defaultKey, CATEGORY_MAIN);
    }

    private static void addMapping(AccessoryType type, int index, int key) {
        Identifier id = type.getId();
        KeyMapping mapping = IMPL.createMapping("key." + id.getNamespace() + "." + id.getPath() + "_" + index, key);

        mappedSlotMappings.computeIfAbsent(type, _ -> new ArrayList<>()).add(mapping);
        orderedSlotMappings.add(mapping);
    }

    @ApiStatus.Internal
    public static void reloadRegisteredKeybinds(Runnable loadFunction) {
        ArrayList<KeyMapping> list = new ArrayList<>();

        LocalPlayer player = Minecraft.getInstance().player;

        if (player != null) {
            ImmutableSet<AccessoryType> keyBoundSlotTypes = OhmegaServerConfig.getKeyboundSlotTypes();
            int keyboundSize = keyBoundSlotTypes.size();
            mappedSlotMappings = new HashMap<>(keyboundSize);
            IdentityHashMap<AccessoryType, Integer> typeCountMap = new IdentityHashMap<>(keyboundSize);
            AccessoryData data = OhmegaDataAttachments.getData(player);
            int slotsSize = data.size();
            orderedSlotMappings = new ArrayList<>(slotsSize);

            if (OhmegaServerConfig.getData().disableAccessoryTypes().get()) {
                for (int i = 0; i < slotsSize; i++) {
                    addMapping(AccessoryType.GENERIC.get(), i, GLFW.GLFW_KEY_UNKNOWN);
                }
            } else {
                for (AccessoryType type : data.getTypes()) {
                    if (keyBoundSlotTypes.contains(type)) {
                        int index = typeCountMap.getOrDefault(type, 0);
                        int key;

                        if (type.equals(AccessoryType.UTILITY.get())) {
                            if (index == 0) {
                                key = GLFW.GLFW_KEY_G;
                            } else if (index == 1) {
                                key = GLFW.GLFW_KEY_V;
                            } else {
                                key = GLFW.GLFW_KEY_UNKNOWN;
                            }
                        } else if (type.equals(AccessoryType.SPECIAL.get())) {
                            if (index == 0) {
                                key = GLFW.GLFW_KEY_B;
                            } else {
                                key = GLFW.GLFW_KEY_UNKNOWN;
                            }
                        } else {
                            key = GLFW.GLFW_KEY_UNKNOWN;
                        }

                        addMapping(type, index, key);
                        typeCountMap.put(type, index + 1);
                    }
                }
            }
        }

        for (ArrayList<KeyMapping> bindList : mappedSlotMappings.values()) {
            list.addAll(bindList);
        }

        Options options = Minecraft.getInstance().options;
        options.keyMappings = ArrayUtils.addAll(Arrays
                .stream(options.keyMappings)
                .filter(v -> !OhmegaKeyMappings.isInstance(v))
                .toList()
                .toArray(new KeyMapping[0]), list.toArray(new KeyMapping[0]));

        loadFunction.run();
    }

    /**
     * Retrieve the slot mappings, mapped to their respective {@link AccessoryType}s
     * @return a map of {@link AccessoryType}s to their key-mappings, in order
     */
    public static @NonNull Map<@NonNull AccessoryType, @NonNull ArrayList<@NonNull KeyMapping>> getMappedSlotMappings() {
        return mappedSlotMappings;
    }

    /**
     * Get the key-mapping associated with an accessory type at a given index (no throw)
     * @param type the {@link AccessoryType} from which to get the associated mappings
     * @param index the index ordinal
     * @return the key-mapping associated with the {@code index}-th slot of a given {@link AccessoryType}
     */
    public static @Nullable KeyMapping getMapping(@NonNull AccessoryType type, int index) {
        ArrayList<KeyMapping> list = mappedSlotMappings.get(type);

        if (list != null && list.size() > index) {
            return list.get(index);
        }

        return null;
    }

    /**
     * Returns a flat list of the key-mappings, in order of their placement in the {@link AccessoryData}
     * @return an ordered list of key-mappings associated with accessory slots
     */
    public static @NonNull List<@NonNull KeyMapping> getMappings() {
        return orderedSlotMappings;
    }

    @LoaderService
    public interface Service {
        @NonNull KeyMapping createMapping(@NonNull String name, int key);

        boolean isInstance(@NonNull KeyMapping other);
    }
}
