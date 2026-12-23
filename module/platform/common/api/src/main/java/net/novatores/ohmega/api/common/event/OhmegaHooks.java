package net.novatores.ohmega.api.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.resources.Identifier;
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
import net.novatores.ohmega.api.common.menu.IAccessoryMenu;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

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

    public static void accessoryBind() {
        IMPL.accessoryBind();
    }

    public static void accessoryTickPost(LivingEntity entity, ItemStack stack) {
        IMPL.accessoryTickPost(entity, stack);
    }

    public static boolean accessoryTickPre(LivingEntity entity, ItemStack stack) {
        return IMPL.accessoryTickPre(entity, stack);
    }

    public static boolean allowWalkOnPowderSnow(ItemStack stack, boolean original) {
        return IMPL.allowWalkOnPowderSnow(stack, original);
    }

    public static void attachData(AccessoryData data, LivingEntity entity) {
        IMPL.attachData(data, entity);
    }

    public static boolean autoSync(ItemStack stack, boolean original) {
        return IMPL.autoSync(stack, original);
    }

    public static byte autoSyncModulo(ItemStack stack, byte original) {
        return IMPL.autoSyncModulo(stack, original);
    }

    public static boolean canEquip(LivingEntity entity, ItemStack stack, AccessoryContext context, boolean original) {
        return IMPL.canEquip(entity, stack, context, original);
    }

    public static boolean canUnequip(LivingEntity entity, ItemStack stack, boolean original) {
        return IMPL.canUnequip(entity, stack, original);
    }

    public static boolean compatibleWith(ItemStack stack, ItemStack other, boolean original) {
        return IMPL.compatibleWith(stack, other, original);
    }

    public static boolean equip(LivingEntity entity, ItemStack stack, AccessoryContext context) {
        return IMPL.equip(entity, stack, context);
    }

    public static SoundData equipSound(ItemStack stack, SoundData original) {
        return IMPL.equipSound(stack, original);
    }

    public static boolean isPiglinSafe(ItemStack stack, boolean original) {
        return IMPL.isPiglinSafe(stack, original);
    }

    public static BooleanBooleanPair keybindUse(Player player, ItemStack stack) {
        return IMPL.keybindUse(player, stack);
    }

    public static double mobVisibility(ItemStack stack, Entity targetingEntity, double original) {
        return IMPL.mobVisibility(stack, targetingEntity, original);
    }

    public static Map<Item, BooleanObjectPair<AccessoryType>> overrideTypes() {
        return IMPL.overrideTypes();
    }

    public static boolean preferInventoryTick(ItemStack stack, boolean original) {
        return IMPL.preferInventoryTick(stack, original);
    }

    public static boolean preferVanillaUse(ItemStack stack, boolean original) {
        return IMPL.preferVanillaUse(stack, original);
    }

    public static Map<Identifier, AccessoryType> registerAccessoryTypes() {
        return IMPL.registerAccessoryTypes();
    }

    public static boolean shouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original) {
        return IMPL.shouldDropOnDeath(stack, entity, original);
    }

    public static void toggleExtensionEventPost(@NonNull IAccessoryMenu accessoryMenu, boolean value) {
        IMPL.toggleExtensionEventPost(accessoryMenu, value);
    }

    public static boolean toggleExtensionEventPre(@NonNull IAccessoryMenu accessoryMenu, boolean value) {
        return IMPL.toggleExtensionEventPre(accessoryMenu, value);
    }

    public static boolean unequip(LivingEntity entity, ItemStack stack, AccessoryContext context) {
        return IMPL.unequip(entity, stack, context);
    }

    @LoaderService
    public interface Service {
        void accessoryBind();

        void accessoryTickPost(LivingEntity entity, ItemStack stack);

        boolean accessoryTickPre(LivingEntity entity, ItemStack stack);

        boolean allowWalkOnPowderSnow(ItemStack stack, boolean original);

        void attachData(AccessoryData data, LivingEntity entity);

        boolean autoSync(ItemStack stack, boolean original);

        byte autoSyncModulo(ItemStack stack, byte original);

        boolean canEquip(LivingEntity entity, ItemStack stack, AccessoryContext context, boolean original);

        boolean canUnequip(LivingEntity entity, ItemStack stack, boolean original);

        boolean compatibleWith(ItemStack stack, ItemStack other, boolean original);

        boolean equip(LivingEntity entity, ItemStack stack, AccessoryContext context);

        SoundData equipSound(ItemStack stack, SoundData original);

        boolean isPiglinSafe(ItemStack stack, boolean original);

        BooleanBooleanPair keybindUse(Player player, ItemStack stack);

        double mobVisibility(ItemStack stack, Entity targetingEntity, double original);

        Map<Item, BooleanObjectPair<AccessoryType>> overrideTypes();

        boolean preferInventoryTick(ItemStack stack, boolean original);

        boolean preferVanillaUse(ItemStack stack, boolean original);

        Map<Identifier, AccessoryType> registerAccessoryTypes();

        boolean shouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original);

        void toggleExtensionEventPost(@NonNull IAccessoryMenu accessoryMenu, boolean value);

        boolean toggleExtensionEventPre(@NonNull IAccessoryMenu accessoryMenu, boolean value);

        boolean unequip(LivingEntity entity, ItemStack stack, AccessoryContext context);
    }
}
