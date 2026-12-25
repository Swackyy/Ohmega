package net.novatores.ohmega.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.ModLoader;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.event.AccessoryAllowWalkOnPowderSnowEvent;
import net.novatores.ohmega.api.common.event.AccessoryAttachDataEvent;
import net.novatores.ohmega.api.common.event.AccessoryAutoSyncEvent;
import net.novatores.ohmega.api.common.event.AccessoryAutoSyncModuloEvent;
import net.novatores.ohmega.api.common.event.AccessoryBindEvent;
import net.novatores.ohmega.api.common.event.AccessoryCanEquipEvent;
import net.novatores.ohmega.api.common.event.AccessoryCanUnequipEvent;
import net.novatores.ohmega.api.common.event.AccessoryCompatibleWithEvent;
import net.novatores.ohmega.api.common.event.AccessoryEquipEvent;
import net.novatores.ohmega.api.common.event.AccessoryEquipSoundEvent;
import net.novatores.ohmega.api.common.event.AccessoryIsPiglinSafeEvent;
import net.novatores.ohmega.api.common.event.AccessoryMobVisibilityEvent;
import net.novatores.ohmega.api.common.event.AccessoryOverrideTypesEvent;
import net.novatores.ohmega.api.common.event.AccessoryPreferInventoryTickEvent;
import net.novatores.ohmega.api.common.event.AccessoryPreferVanillaUseEvent;
import net.novatores.ohmega.api.common.event.AccessoryShouldDropOnDeathEvent;
import net.novatores.ohmega.api.common.event.AccessoryTickEvent;
import net.novatores.ohmega.api.common.event.AccessoryToggleExtensionEvent;
import net.novatores.ohmega.api.common.event.AccessoryUnequipEvent;
import net.novatores.ohmega.api.common.event.AccessoryUseEvent;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import net.novatores.ohmega.api.common.event.RegisterAccessoryTypesEvent;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.SoundData;
import net.novatores.ohmega.api.common.menu.IAccessoryMenu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

@SuppressWarnings("unused")
public final class OhmegaHooksImpl implements OhmegaHooks.Service {
    @Override
    public void accessoryBind() {
        ModLoader.postEvent(new AccessoryBindEvent());
    }

    @Override
    public void accessoryTickPost(LivingEntity entity, ItemStack stack) {
        AccessoryTickEvent.Post.BUS.post(new AccessoryTickEvent.Post(entity, stack));
    }

    @Override
    public boolean accessoryTickPre(LivingEntity entity, ItemStack stack) {
        return AccessoryTickEvent.Pre.BUS.post(new AccessoryTickEvent.Pre(entity, stack));
    }

    @Override
    public boolean allowWalkOnPowderSnow(ItemStack stack, boolean original) {
        return AccessoryAllowWalkOnPowderSnowEvent.BUS.fire(new AccessoryAllowWalkOnPowderSnowEvent(stack, original)).returnValue;
    }

    @Override
    public void attachData(AccessoryData data, LivingEntity entity) {
        AccessoryAttachDataEvent.BUS.post(new AccessoryAttachDataEvent(data, entity));
    }

    @Override
    public boolean autoSync(ItemStack stack, boolean original) {
        return AccessoryAutoSyncEvent.BUS.fire(new AccessoryAutoSyncEvent(stack, original)).returnValue;
    }

    @Override
    public byte autoSyncModulo(ItemStack stack, byte original) {
        return AccessoryAutoSyncModuloEvent.BUS.fire(new AccessoryAutoSyncModuloEvent(stack, original)).returnValue;
    }

    @Override
    public boolean canEquip(LivingEntity entity, ItemStack stack, AccessoryContext context, boolean original) {
        return AccessoryCanEquipEvent.BUS.fire(new AccessoryCanEquipEvent(entity, stack, context, original)).returnValue;
    }

    @Override
    public boolean canUnequip(LivingEntity entity, ItemStack stack, boolean original) {
        return AccessoryCanUnequipEvent.BUS.fire(new AccessoryCanUnequipEvent(entity, stack, original)).returnValue;
    }

    @Override
    public boolean compatibleWith(ItemStack stack, ItemStack other, boolean original) {
        return AccessoryCompatibleWithEvent.BUS.fire(new AccessoryCompatibleWithEvent(stack, other, original)).returnValue;
    }

    @Override
    public boolean equip(LivingEntity entity, ItemStack stack, AccessoryContext context) {
        return AccessoryEquipEvent.BUS.post(new AccessoryEquipEvent(entity, stack, context));
    }

    @Override
    public SoundData equipSound(ItemStack stack, SoundData original) {
        return AccessoryEquipSoundEvent.BUS.fire(new AccessoryEquipSoundEvent(stack, original)).returnValue;
    }

    @Override
    public boolean isPiglinSafe(ItemStack stack, boolean original) {
        return AccessoryIsPiglinSafeEvent.BUS.fire(new AccessoryIsPiglinSafeEvent(stack, original)).returnValue;
    }

    @Override
    public BooleanBooleanPair keybindUse(Player player, ItemStack stack) {
        MutableBoolean shouldSynchronise = new MutableBoolean(false);

        return BooleanBooleanPair.of(AccessoryUseEvent.BUS.post(new AccessoryUseEvent(player, stack, shouldSynchronise)),
                shouldSynchronise.booleanValue());
    }

    @Override
    public double mobVisibility(ItemStack stack, Entity targetingEntity, double original) {
        return AccessoryMobVisibilityEvent.BUS.fire(new AccessoryMobVisibilityEvent(stack, targetingEntity, original)).returnValue;
    }

    @Override
    public Map<Item, BooleanObjectPair<AccessoryType>> overrideTypes() {
        Map<Item, BooleanObjectPair<AccessoryType>> map = new IdentityHashMap<>();

        ModLoader.postEvent(new AccessoryOverrideTypesEvent(map));
        return map;
    }

    @Override
    public boolean preferInventoryTick(ItemStack stack, boolean original) {
        return AccessoryPreferInventoryTickEvent.BUS.fire(new AccessoryPreferInventoryTickEvent(stack, original)).returnValue;
    }

    @Override
    public boolean preferVanillaUse(ItemStack stack, boolean original) {
        return AccessoryPreferVanillaUseEvent.BUS.fire(new AccessoryPreferVanillaUseEvent(stack, original)).returnValue;
    }

    @Override
    public Map<Identifier, AccessoryType> registerAccessoryTypes() {
        Map<Identifier, AccessoryType> map = new HashMap<>();

        RegisterAccessoryTypesEvent.BUS.post(new RegisterAccessoryTypesEvent(map));
        return map;
    }

    @Override
    public boolean shouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original) {
        return AccessoryShouldDropOnDeathEvent.BUS.fire(new AccessoryShouldDropOnDeathEvent(stack, entity, original)).returnValue;
    }

    @Override
    public void toggleExtensionEventPost(@NonNull IAccessoryMenu accessoryMenu, boolean value) {
        AccessoryToggleExtensionEvent.Post.BUS.post(new AccessoryToggleExtensionEvent.Post(accessoryMenu, value));
    }

    @Override
    public boolean toggleExtensionEventPre(@NonNull IAccessoryMenu accessoryMenu, boolean value) {
        return AccessoryToggleExtensionEvent.Pre.BUS.post(new AccessoryToggleExtensionEvent.Pre(accessoryMenu, value));
    }

    @Override
    public boolean unequip(LivingEntity entity, ItemStack stack, AccessoryContext context) {
        return AccessoryUnequipEvent.BUS.post(new AccessoryUnequipEvent(entity, stack, context));
    }
}
