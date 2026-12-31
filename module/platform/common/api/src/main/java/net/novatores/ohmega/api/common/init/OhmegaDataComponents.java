package net.novatores.ohmega.api.common.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Holds Ohmega's registered data components
 */
public final class OhmegaDataComponents {
    private static final @NonNull Service IMPL = Ohmega.loadService(Service.class);

    private OhmegaDataComponents() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    /**
     * Retrieve the registered active accessory modifiers data component type
     * @return the registered active accessory modifiers singleton data component type instance
     * @apiNote See {@link #getAccessoryActiveModifiers(ItemStack)}
     */
    public static DataComponentType<ItemAttributeModifiers> getAccessoryActiveModifiers() {
        return IMPL.getAccessoryActiveModifiers();
    }

    /**
     * Retrieve the registered accessory active data component type
     * @return the registered accessory active singleton data component type instance
     * @apiNote See {@link #isActive(ItemStack)}
     */
    public static DataComponentType<Boolean> getActive() {
        return IMPL.getActive();
    }

    /**
     * Retrieve the registered accessory slot index data component type.
     * Maintaining the validity of the stored index is handled automatically by Ohmega
     * @return the registered accessory slot index singleton data component type instance
     * @apiNote See {@link #getSlotIndex(ItemStack)}
     */
    public static DataComponentType<Integer> getSlotIndex() {
        return IMPL.getSlotIndex();
    }

    /**
     * Retrieve the registered active accessory slot modifiers data component type
     * @return the registered active accessory slot modifiers singleton data component type instance
     * @apiNote See {@link #getSlotActiveModifiers(ItemStack)}
     */
    public static DataComponentType<ItemAttributeModifiers> getSlotActiveModifiers() {
        return IMPL.getSlotActiveModifiers();
    }

    @ApiStatus.Internal
    public static DataComponentType<Boolean> createActive() {
        return DataComponentType.<Boolean>builder()
                .persistent(Codec.BOOL)
                .networkSynchronized(ByteBufCodecs.BOOL)
                .build();
    }

    @ApiStatus.Internal
    public static DataComponentType<ItemAttributeModifiers> createItemAttributeModifiers() {
        return DataComponentType.<ItemAttributeModifiers>builder()
                .persistent(ItemAttributeModifiers.CODEC)
                .networkSynchronized(ItemAttributeModifiers.STREAM_CODEC)
                .cacheEncoding()
                .build();
    }

    @ApiStatus.Internal
    public static DataComponentType<Integer> createSlotIndex() {
        return DataComponentType.<Integer>builder()
                .persistent(Codec.INT)
                .networkSynchronized(ByteBufCodecs.VAR_INT)
                .build();
    }

    /**
     * Gets the accessory active modifiers on an {@link ItemStack} and avoids {@code null} dereferencing by providing a default value fallback
     * @param stack the {@link ItemStack} to fetch the bound data from
     * @return the {@link ItemAttributeModifiers} used as accessory attribute modifiers bound to the passed stack
     */
    public static @NonNull ItemAttributeModifiers getAccessoryActiveModifiers(ItemStack stack) {
        return stack.getOrDefault(getAccessoryActiveModifiers(), ItemAttributeModifiers.EMPTY);
    }

    /**
     * Gets the active state on an {@link ItemStack} and avoids {@code null} dereferencing by providing a default value fallback
     * @param stack the {@link ItemStack} to fetch the bound data from
     * @return the active state bound to the passed stack
     */
    public static boolean isActive(ItemStack stack) {
        return stack.getOrDefault(getActive(), false);
    }

    /**
     * Gets the slot index on an {@link ItemStack} and avoids {@code null} dereferencing by providing a default value fallback
     * @param stack the {@link ItemStack} to fetch the bound data from
     * @return the slot index bound to the passed stack
     */
    public static int getSlotIndex(ItemStack stack) {
        return stack.getOrDefault(getSlotIndex(), -1);
    }

    /**
     * Gets the slot active modifiers on an {@link ItemStack} and avoids {@code null} dereferencing by providing a default value fallback
     * @param stack the {@link ItemStack} to fetch the bound data from
     * @return the {@link ItemAttributeModifiers} used as slot attribute modifiers bound to the passed stack
     */
    public static @NonNull ItemAttributeModifiers getSlotActiveModifiers(ItemStack stack) {
        return stack.getOrDefault(getSlotActiveModifiers(), ItemAttributeModifiers.EMPTY);
    }

    @LoaderService
    public interface Service {
        @NonNull String ACCESSORY_ACTIVE_MODIFIERS_KEY = "accessory_active_modifiers";
        @NonNull String ACTIVE_KEY = "active";
        @NonNull String SLOT_INDEX_KEY = "slot_index";
        @NonNull String SLOT_ACTIVE_MODIFIERS_KEY = "slot_active_modifiers";

        @NonNull DataComponentType<@NonNull ItemAttributeModifiers> getAccessoryActiveModifiers();

        @NonNull DataComponentType<@NonNull Boolean> getActive();

        @NonNull DataComponentType<@NonNull Integer> getSlotIndex();

        @NonNull DataComponentType<@NonNull ItemAttributeModifiers> getSlotActiveModifiers();
    }
}
