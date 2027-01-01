package net.novatores.ohmega.api.common.item;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * An immutable decorator class for {@link IAccessory} that wraps functions with corresponding event invocations.
 * Every accessory will be wrapped with this class
 * @apiNote This is not the accessory interface, but a wrapper class for it that is mostly handled internally by Ohmega,
 * you'll want to use {@link IAccessory} instead if creating an accessory
 */
public final class Accessory implements IAccessory {
    private final @NonNull IAccessory inner;

    @ApiStatus.Internal
    public Accessory(@NonNull IAccessory inner) {
        this.inner = inner;
    }

    @Override
    public void accessoryTick(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        if (!OhmegaHooks.accessoryTickPre(stack, entity)) {
            inner.accessoryTick(stack, entity);
            OhmegaHooks.accessoryTickPost(stack, entity);
        }
    }

    @Override
    public boolean allowWalkOnPowderSnow(@NonNull ItemStack stack) {
        return OhmegaHooks.accessoryAllowWalkOnPowderSnow(stack, inner.allowWalkOnPowderSnow(stack));
    }

    @Override
    public byte autoSyncTickInterval(@NonNull ItemStack stack) {
        return OhmegaHooks.accessoryAutoSyncTickInterval(stack, inner.autoSyncTickInterval(stack));
    }

    @Override
    public boolean canEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return OhmegaHooks.accessoryCanEquip(stack, entity, context, inner.canEquip(stack, entity, context));
    }

    @Override
    public boolean canUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return OhmegaHooks.accessoryCanUnequip(stack, entity, context, inner.canUnequip(stack, entity, context));
    }

    @Override
    public boolean compatibleWith(@NonNull ItemStack stack, @NonNull ItemStack other) {
        return OhmegaHooks.accessoryCompatibleWith(stack, other, inner.compatibleWith(stack, other));
    }

    @Override
    public @Nullable SoundData getEquipSound(@NonNull ItemStack stack) {
        return OhmegaHooks.accessoryGetEquipSound(stack, inner.getEquipSound(stack));
    }

    @Override
    public double getMobVisibilityMultiplier(@NonNull ItemStack stack, @Nullable Entity targetingEntity) {
        return OhmegaHooks.accessoryGetMobVisibilityMultiplier(stack, targetingEntity, inner.getMobVisibilityMultiplier(stack, targetingEntity));
    }

    @Override
    public boolean isPiglinSafe(@NonNull ItemStack stack) {
        return OhmegaHooks.accessoryIsPiglinSafe(stack, inner.isPiglinSafe(stack));
    }

    @Override
    public void onEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        if (!OhmegaHooks.accessoryOnEquip(stack, entity, context)) {
            inner.onEquip(stack, entity, context);
        }
    }

    @Override
    public boolean onKeybindPress(@NonNull ItemStack stack, @NonNull Player player) {
        BooleanBooleanPair pair = OhmegaHooks.accessoryOnKeybindPress(stack, player);

        if (!pair.firstBoolean()) {
            return inner.onKeybindPress(stack, player);
        }

        return pair.secondBoolean();
    }

    @Override
    public boolean onKeybindRelease(@NonNull ItemStack stack, @NonNull Player player) {
        BooleanBooleanPair pair = OhmegaHooks.accessoryOnKeybindRelease(stack, player);

        if (!pair.firstBoolean()) {
            return inner.onKeybindRelease(stack, player);
        }

        return pair.secondBoolean();
    }

    @Override
    public void onUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        if (!OhmegaHooks.accessoryOnUnequip(stack, entity, context)) {
            inner.onUnequip(stack, entity, context);
        }
    }

    @Override
    public boolean shouldAutoSync(@NonNull ItemStack stack) {
        return OhmegaHooks.accessoryShouldAutoSync(stack, inner.shouldAutoSync(stack));
    }

    @Override
    public boolean shouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        return OhmegaHooks.accessoryShouldDropOnDeath(stack, entity, inner.shouldDropOnDeath(stack, entity));
    }

    @Override
    public boolean shouldPreferInventoryTick(@NonNull ItemStack stack) {
        return OhmegaHooks.accessoryShouldPreferInventoryTick(stack, inner.shouldPreferInventoryTick(stack));
    }

    @Override
    public boolean shouldPreferVanillaUse(@NonNull ItemStack stack) {
        return OhmegaHooks.accessoryShouldPreferVanillaUse(stack, inner.shouldPreferVanillaUse(stack));
    }

    /**
     * Retrieve the internally wrapped raw {@link IAccessory} instance stored within this wrapper
     * @return the wrapped {@link IAccessory} instance stored within this class
     * @apiNote Do not use this unless you have good reason.
     * The decision of exposing the wrapped object instead of simply overriding {@link Object#equals(Object)} was to give developers
     * more versatility with the API, such as for checking if other accessories are subclasses of this (wrapped) one
     */
    public @NonNull IAccessory unwrap() {
        return inner;
    }
}
