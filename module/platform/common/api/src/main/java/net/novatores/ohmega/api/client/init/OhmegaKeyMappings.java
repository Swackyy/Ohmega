package net.novatores.ohmega.api.client.init;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.blaze3d.platform.InputConstants;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenCustomHashMap;
import it.unimi.dsi.fastutil.objects.ObjectCollection;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.accessorytype.AccessorySlotKeyMapping;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.util.LoaderService;
import net.novatores.ohmega.api.common.util.struct.OhmegaHashStrategies;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import org.lwjgl.glfw.GLFW;

import java.util.Arrays;

/**
 * Holds and dynamically registers accessory slot key-mappings, as well as common, {@code static} other key-mappings used by Ohmega
 */
public final class OhmegaKeyMappings {
    private static final @NonNull Service IMPL = OhmegaClient.loadService(Service.class);

    private OhmegaKeyMappings() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    public static final KeyMapping.@NonNull Category CATEGORY_MAIN = KeyMapping.Category.register(Ohmega.id("main"));
    public static final KeyMapping.@NonNull Category CATEGORY_ACCESSORY_SLOTS = KeyMapping.Category.register(Ohmega.id("accessory_slots"));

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

    private static @NonNull Int2ObjectMap<@NonNull AccessorySlotKeyMapping> accessorySlotKeyMappings = Int2ObjectMaps.emptyMap();

    private static KeyMapping key(String key, int defaultKey) {
        return new KeyMapping("key." + Ohmega.MODID + '.' + key, InputConstants.Type.KEYSYM, defaultKey, CATEGORY_MAIN);
    }

    private static void addAccessoryTypeMapping(AccessoryType type, int index, int ordinal, int key) {
        Identifier id = type.getId();
        accessorySlotKeyMappings.put(index, IMPL.createSlotMapping("key." + id.getNamespace() + "." + id.getPath() + "_" + ordinal, key, index));
    }

    @ApiStatus.Internal
    public static void reloadRegisteredKeybinds(Runnable loadFunction) {
        LocalPlayer player = Minecraft.getInstance().player;

        if (player != null) {
            AccessoryData data = OhmegaDataAttachments.getData(player);
            int slotsSize = data.size();
            accessorySlotKeyMappings = new Int2ObjectOpenHashMap<>();

            if (OhmegaServerConfig.getData().disableAccessoryTypes().get()) {
                for (int i = 0; i < slotsSize; i++) {
                    addAccessoryTypeMapping(AccessoryType.GENERIC.get(), i, i, GLFW.GLFW_KEY_UNKNOWN);
                }
            } else {
                int size = data.size();
                ImmutableList<AccessoryType> types = data.getTypes();
                ImmutableSet<AccessoryType> keyBoundSlotTypes = OhmegaServerConfig.getKeyboundSlotTypes();
                int keyboundSize = keyBoundSlotTypes.size();
                Object2IntOpenCustomHashMap<AccessoryType> typeCountMap = new Object2IntOpenCustomHashMap<>(keyboundSize, OhmegaHashStrategies.identity());

                for (int i = 0; i < size; i++) {
                    AccessoryType type = types.get(i);

                    if (keyBoundSlotTypes.contains(type)) {
                        int ordinal = typeCountMap.getOrDefault(type, 0);
                        int key;

                        if (type.equals(AccessoryType.UTILITY.get())) {
                            if (ordinal == 0) {
                                key = GLFW.GLFW_KEY_G;
                            } else if (ordinal == 1) {
                                key = GLFW.GLFW_KEY_V;
                            } else {
                                key = GLFW.GLFW_KEY_UNKNOWN;
                            }
                        } else if (type.equals(AccessoryType.SPECIAL.get())) {
                            if (ordinal == 0) {
                                key = GLFW.GLFW_KEY_B;
                            } else {
                                key = GLFW.GLFW_KEY_UNKNOWN;
                            }
                        } else {
                            key = GLFW.GLFW_KEY_UNKNOWN;
                        }

                        addAccessoryTypeMapping(type, i, ordinal, key);
                        typeCountMap.put(type, ordinal + 1);
                    }
                }
            }
        }

        Options options = Minecraft.getInstance().options;
        // todo: dont use stream api bc i no like (this is a project wide request basically)
        options.keyMappings = ArrayUtils.addAll(Arrays
                .stream(options.keyMappings)
                .filter(v -> !(v instanceof AccessorySlotKeyMapping))
                .toList()
                .toArray(new KeyMapping[0]), accessorySlotKeyMappings.values().toArray(new KeyMapping[0]));

        loadFunction.run();
    }

    /**
     * Get the key-mapping associated with a given accessory slot index
     * @param index the index ordinal
     * @return the key-mapping associated with the {@code index}-th accessory slot
     */
    public static @Nullable AccessorySlotKeyMapping getSlotMapping(int index) {
        if (accessorySlotKeyMappings.containsKey(index)) {
            return accessorySlotKeyMappings.get(index);
        }

        return null;
    }

    /**
     * Returns a flat list of the key-mappings
     * @return a list of key-mappings associated with accessory slots
     */
    public static @NonNull ObjectCollection<@NonNull AccessorySlotKeyMapping> getSlotMappings() {
        return accessorySlotKeyMappings.values();
    }

    @LoaderService
    public interface Service {
        @NonNull AccessorySlotKeyMapping createSlotMapping(@NonNull String name, int key, int index);
    }
}
