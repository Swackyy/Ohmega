package net.novatores.ohmega.api.client.util;

import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.client.accessorytype.AccessorySlotKeyMapping;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.init.OhmegaDataComponents;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.datagen.client.OhmegaLangHelper;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

public final class OhmegaClientUtil {
    private OhmegaClientUtil() {}

    /**
     * A utility method used to get a description for key-bound capable accessories
     * @param stack {@link ItemStack} instance of an accessory
     * @param bindKey the translatable key for use when a key-bind is applicable for this stack,
     * use '%s' for the bind key replacement in your translation
     * @param nonBindKey the translatable key for use when a key-bind is not applicable for this stack
     * @return example: "Press G to toggle flight", "Allows the wearer to fly"
     * @apiNote You should most likely use {@link #getBindTooltip(ItemStack)} as it is easier
     * and uses standardised key formats that work with {@link OhmegaLangHelper}
     */
    public static @NonNull MutableComponent getBindTooltip(@NonNull ItemStack stack, @NonNull String bindKey, @NonNull String nonBindKey) {
        Player player = Minecraft.getInstance().player;

        if (player != null) {
            int index = OhmegaDataComponents.getSlotIndex(stack);

            if (index >= 0) {
                AccessoryData data = OhmegaDataAttachments.getData(player);

                if (index < data.size()) {
                    Accessory accessory = Accessories.get(stack.getItem());
                    boolean flag = false;

                    if (accessory != null) {
                        for (AccessoryType keyboundType : OhmegaServerConfig.getKeyboundSlotTypes()) {
                            if (data.getTypes().contains(keyboundType)) {
                                flag = true;
                                break;
                            }
                        }
                    }

                    if (flag && index < data.size()) {
                        AccessorySlotKeyMapping mapping = OhmegaKeyMappings.getSlotMapping(index);

                        if (mapping != null) {
                            return Component.translatable(bindKey, mapping.getTranslatedKeyMessage()).withStyle(ChatFormatting.GRAY);
                        }
                    }
                }
            }
        }

        return Component.translatable(nonBindKey).withStyle(ChatFormatting.GRAY);
    }

    /**
     * A shortcut method to {@link #getBindTooltip(ItemStack, String, String)} that uses standardised key formats
     * that work with {@link OhmegaLangHelper}
     * @param stack {@link ItemStack} instance of an accessory
     * @return example: "Press G to toggle flight", "Allows the wearer to fly"
     */
    public static @NonNull MutableComponent getBindTooltip(@NonNull ItemStack stack) {
        String id = stack.getItem().getDescriptionId();

        return getBindTooltip(stack, id + ".tooltip.keybind", id + ".tooltip");
    }

    /**
     * Retrieves the possibly {@code null} {@link KeyMapping} instance associated with the slot index of an accessory item's {@link ItemStack}
     * @param stack {@link ItemStack} instance of an accessory
     * @return the key-mapping instance corresponding to the slot index
     */
    public static @Nullable KeyMapping getKeyMapping(@NonNull ItemStack stack) {


        return null;
    }

    /**
     * This is automatically applied internally
     * @param item accessory item
     * @return example: "Accessory Type: Utility"
     */
    public static @NonNull MutableComponent getTypeTooltip(@NonNull Item item) {
        return Component.translatable(Ohmega.MODID + ".accessory_type",
                Accessories.getType(Minecraft.getInstance().player, item).getTranslation().getString()
        ).withStyle(ChatFormatting.DARK_GRAY);
    }

    @ApiStatus.Internal
    public static String widgetTranslationKey(String key) {
        return "widget." + Ohmega.MODID + '.' + key;
    }
}
