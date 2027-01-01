package net.novatores.ohmega.api.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.SoundData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Map;

/**
 * Common event postings, mostly used internally, however you may find invoking them yourself useful in certain scenarios
 * @apiNote Currently the event postings are not documented, but this may change in the future.
 * The names should, however, be informative enough to use them
 */
public final class OhmegaHooks {
    private static final @NonNull Service IMPL = Ohmega.loadService(Service.class);

    private OhmegaHooks() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    public static void accessoriesBind() {
        IMPL.accessoriesBind();
    }

    public static @NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> accessoriesOverrideTypes() {
        return IMPL.accessoriesOverrideTypes();
    }

    public static @NonNull ArrayList<@NonNull AccessoryType> accessoriesRegisterTypes() {
        return IMPL.accessoriesRegisterTypes();
    }

    public static boolean accessoryAllowWalkOnPowderSnow(@NonNull ItemStack stack, boolean original) {
        return IMPL.accessoryAllowWalkOnPowderSnow(stack, original);
    }

    public static byte accessoryAutoSyncTickInterval(@NonNull ItemStack stack, byte original) {
        return IMPL.accessoryAutoSyncTickInterval(stack, original);
    }

    public static boolean accessoryCanEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        return IMPL.accessoryCanEquip(stack, entity, context, original);
    }

    public static boolean accessoryCanUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context,
                                              boolean original) {
        return IMPL.accessoryCanUnequip(stack, entity, context, original);
    }

    public static boolean accessoryCompatibleWith(@NonNull ItemStack stack, @NonNull ItemStack other, boolean original) {
        return IMPL.accessoryCompatibleWith(stack, other, original);
    }

    public static @Nullable SoundData accessoryGetEquipSound(@NonNull ItemStack stack, @Nullable SoundData original) {
        return IMPL.accessoryGetEquipSound(stack, original);
    }

    public static double accessoryGetMobVisibilityMultiplier(@NonNull ItemStack stack, @Nullable Entity targetingEntity, double original) {
        return IMPL.accessoryGetMobVisibilityMultiplier(stack, targetingEntity, original);
    }

    public static boolean accessoryIsPiglinSafe(@NonNull ItemStack stack, boolean original) {
        return IMPL.accessoryIsPiglinSafe(stack, original);
    }

    public static boolean accessoryOnEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return IMPL.accessoryOnEquip(stack, entity, context);
    }

    public static @NonNull BooleanBooleanPair accessoryOnKeybindPress(@NonNull ItemStack stack, @NonNull Player player) {
        return IMPL.accessoryOnKeybindPress(stack, player);
    }

    public static @NonNull BooleanBooleanPair accessoryOnKeybindRelease(@NonNull ItemStack stack, @NonNull Player player) {
        return IMPL.accessoryOnKeybindRelease(stack, player);
    }

    public static boolean accessoryOnUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return IMPL.accessoryOnUnequip(stack, entity, context);
    }

    public static boolean accessoryShouldAutoSync(@NonNull ItemStack stack, boolean original) {
        return IMPL.accessoryShouldAutoSync(stack, original);
    }

    public static boolean accessoryShouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original) {
        return IMPL.accessoryShouldDropOnDeath(stack, entity, original);
    }

    public static boolean accessoryShouldPreferInventoryTick(@NonNull ItemStack stack, boolean original) {
        return IMPL.accessoryShouldPreferInventoryTick(stack, original);
    }

    public static boolean accessoryShouldPreferVanillaUse(@NonNull ItemStack stack, boolean original) {
        return IMPL.accessoryShouldPreferVanillaUse(stack, original);
    }

    public static void accessoryTickPost(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        IMPL.accessoryTickPost(stack, entity);
    }

    public static boolean accessoryTickPre(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        return IMPL.accessoryTickPre(stack, entity);
    }

    public static void entityAttachAccessoryData(@NonNull AccessoryData data, @NonNull LivingEntity entity) {
        IMPL.entityAttachAccessoryData(data, entity);
    }

    public static void menuExtensionAddSlotsPost(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                                   @NonNull AccessoryData data) {
        IMPL.menuExtensionAddSlotsPost(extension, adder, data);
    }

    public static boolean menuExtensionAddSlotsPre(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                               @NonNull AccessoryData data) {
        return IMPL.menuExtensionAddSlotsPre(extension, adder, data);
    }

    public static @NonNull AccessorySlot menuExtensionCreateSlot(@NonNull WrappedAccessoryMenuExtension<?> extension, int index, int x, int y,
                                                                 @NonNull AccessorySlot original) {
        return IMPL.menuExtensionCreateSlot(extension, index, x, y, original);
    }

    public static boolean menuExtensionIsVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return IMPL.menuExtensionIsVisible(extension, original);
    }

    public static boolean menuExtensionSetVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return IMPL.menuExtensionSetVisible(extension, original);
    }

    @LoaderService
    public interface Service {
        void accessoriesBind();

        @NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> accessoriesOverrideTypes();

        @NonNull ArrayList<@NonNull AccessoryType> accessoriesRegisterTypes();

        boolean accessoryAllowWalkOnPowderSnow(@NonNull ItemStack stack, boolean original);

        byte accessoryAutoSyncTickInterval(@NonNull ItemStack stack, byte original);

        boolean accessoryCanEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original);

        boolean accessoryCanUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original);

        boolean accessoryCompatibleWith(@NonNull ItemStack stack, @NonNull ItemStack other, boolean original);

        @Nullable SoundData accessoryGetEquipSound(@NonNull ItemStack stack, @Nullable SoundData original);

        double accessoryGetMobVisibilityMultiplier(@NonNull ItemStack stack, @Nullable Entity targetingEntity, double original);

        boolean accessoryIsPiglinSafe(@NonNull ItemStack stack, boolean original);

        boolean accessoryOnEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context);

        @NonNull BooleanBooleanPair accessoryOnKeybindPress(@NonNull ItemStack stack, @NonNull Player player);

        @NonNull BooleanBooleanPair accessoryOnKeybindRelease(@NonNull ItemStack stack, @NonNull Player player);

        boolean accessoryOnUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context);

        boolean accessoryShouldAutoSync(@NonNull ItemStack stack, boolean original);

        boolean accessoryShouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original);

        boolean accessoryShouldPreferInventoryTick(@NonNull ItemStack stack, boolean original);

        boolean accessoryShouldPreferVanillaUse(@NonNull ItemStack stack, boolean original);

        void accessoryTickPost(@NonNull ItemStack stack, @NonNull LivingEntity entity);

        boolean accessoryTickPre(@NonNull ItemStack stack, @NonNull LivingEntity entity);

        void entityAttachAccessoryData(@NonNull AccessoryData data, @NonNull LivingEntity entity);

        void menuExtensionAddSlotsPost(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                         @NonNull AccessoryData data);

        boolean menuExtensionAddSlotsPre(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                         @NonNull AccessoryData data);

        @NonNull AccessorySlot menuExtensionCreateSlot(@NonNull WrappedAccessoryMenuExtension<?> extension, int index, int x, int y,
                                                       @NonNull AccessorySlot original);

        boolean menuExtensionIsVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original);

        boolean menuExtensionSetVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original);
    }
}
