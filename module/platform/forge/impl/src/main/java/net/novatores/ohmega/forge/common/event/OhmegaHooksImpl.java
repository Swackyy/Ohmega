package net.novatores.ohmega.forge.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.ModLoader;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.forge.api.common.event.AccessoriesBindEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoriesOverrideTypesEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoriesRegisterTypesEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryAllowWalkOnPowderSnowEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryAutoSyncTickIntervalEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryCanEquipEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryCanUnequipEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryCompatibleWithEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryGetEquipSoundEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryGetMobVisibilityMultiplierEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryIsPiglinSafeEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryOnEquipEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryOnKeybindPressEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryOnKeybindReleaseEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryOnUnequipEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryShouldPreferInventoryTickEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryShouldPreferVanillaUseEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryShouldAutoSyncEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryShouldDropOnDeathEvent;
import net.novatores.ohmega.forge.api.common.event.AccessoryTickEvent;
import net.novatores.ohmega.forge.api.common.event.EntityAttachAccessoryDataEvent;
import net.novatores.ohmega.forge.api.common.event.MenuExtensionAddSlotsEvent;
import net.novatores.ohmega.forge.api.common.event.MenuExtensionCreateSlotEvent;
import net.novatores.ohmega.forge.api.common.event.MenuExtensionIsVisibleEvent;
import net.novatores.ohmega.forge.api.common.event.MenuExtensionSetVisibleEvent;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.SoundData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;

@SuppressWarnings("unused")
public final class OhmegaHooksImpl implements OhmegaHooks.Service {
    @Override
    public void accessoriesBind() {
        ModLoader.postEvent(new AccessoriesBindEvent());
    }

    @Override
    public @NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> accessoriesOverrideTypes() {
        return ModLoader.postEventWithReturn(new AccessoriesOverrideTypesEvent(new IdentityHashMap<>())).map();
    }

    @Override
    public @NonNull ArrayList<@NonNull AccessoryType> accessoriesRegisterTypes() {
        return AccessoriesRegisterTypesEvent.BUS.fire(new AccessoriesRegisterTypesEvent(new ArrayList<>())).types();
    }

    @Override
    public boolean accessoryAllowWalkOnPowderSnow(@NonNull ItemStack stack, boolean original) {
        return AccessoryAllowWalkOnPowderSnowEvent.BUS.fire(new AccessoryAllowWalkOnPowderSnowEvent(stack, original)).returnValue;
    }

    @Override
    public byte accessoryAutoSyncTickInterval(@NonNull ItemStack stack, byte original) {
        return AccessoryAutoSyncTickIntervalEvent.BUS.fire(new AccessoryAutoSyncTickIntervalEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryCanEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        return AccessoryCanEquipEvent.BUS.fire(new AccessoryCanEquipEvent(stack, entity, context, original)).returnValue;
    }

    @Override
    public boolean accessoryCanUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        return AccessoryCanUnequipEvent.BUS.fire(new AccessoryCanUnequipEvent(stack, entity, context, original)).returnValue;
    }

    @Override
    public boolean accessoryCompatibleWith(@NonNull ItemStack stack, @NonNull ItemStack other, boolean original) {
        return AccessoryCompatibleWithEvent.BUS.fire(new AccessoryCompatibleWithEvent(stack, other, original)).returnValue;
    }

    @Override
    public SoundData accessoryGetEquipSound(@NonNull ItemStack stack, @Nullable SoundData original) {
        return AccessoryGetEquipSoundEvent.BUS.fire(new AccessoryGetEquipSoundEvent(stack, original)).returnValue;
    }

    @Override
    public double accessoryGetMobVisibilityMultiplier(@NonNull ItemStack stack, @Nullable Entity targetingEntity, double original) {
        return AccessoryGetMobVisibilityMultiplierEvent.BUS.fire(
                new AccessoryGetMobVisibilityMultiplierEvent(stack, targetingEntity, original)).returnValue;
    }

    @Override
    public boolean accessoryIsPiglinSafe(@NonNull ItemStack stack, boolean original) {
        return AccessoryIsPiglinSafeEvent.BUS.fire(new AccessoryIsPiglinSafeEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryOnEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return AccessoryOnEquipEvent.BUS.post(new AccessoryOnEquipEvent(stack, entity, context));
    }

    @Override
    public @NonNull BooleanBooleanPair accessoryOnKeybindPress(@NonNull ItemStack stack, @NonNull Player player) {
        AccessoryOnKeybindPressEvent event = new AccessoryOnKeybindPressEvent(stack, player);
        return BooleanBooleanPair.of(AccessoryOnKeybindPressEvent.BUS.post(event), event.shouldNotifyServer);
    }

    @Override
    public @NonNull BooleanBooleanPair accessoryOnKeybindRelease(@NonNull ItemStack stack, @NonNull Player player) {
        AccessoryOnKeybindReleaseEvent event = new AccessoryOnKeybindReleaseEvent(stack, player);
        return BooleanBooleanPair.of(AccessoryOnKeybindReleaseEvent.BUS.post(event), event.shouldNotifyServer);
    }

    @Override
    public boolean accessoryOnUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return AccessoryOnUnequipEvent.BUS.post(new AccessoryOnUnequipEvent(stack, entity, context));
    }

    @Override
    public boolean accessoryShouldAutoSync(@NonNull ItemStack stack, boolean original) {
        return AccessoryShouldAutoSyncEvent.BUS.fire(new AccessoryShouldAutoSyncEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryShouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original) {
        return AccessoryShouldDropOnDeathEvent.BUS.fire(new AccessoryShouldDropOnDeathEvent(stack, entity, original)).returnValue;
    }

    @Override
    public boolean accessoryShouldPreferInventoryTick(@NonNull ItemStack stack, boolean original) {
        return AccessoryShouldPreferInventoryTickEvent.BUS.fire(new AccessoryShouldPreferInventoryTickEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryShouldPreferVanillaUse(@NonNull ItemStack stack, boolean original) {
        return AccessoryShouldPreferVanillaUseEvent.BUS.fire(new AccessoryShouldPreferVanillaUseEvent(stack, original)).returnValue;
    }

    @Override
    public void accessoryTickPost(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        AccessoryTickEvent.Post.BUS.post(new AccessoryTickEvent.Post(stack, entity));
    }

    @Override
    public boolean accessoryTickPre(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        return AccessoryTickEvent.Pre.BUS.post(new AccessoryTickEvent.Pre(stack, entity));
    }

    @Override
    public void entityAttachAccessoryData(@NonNull AccessoryData data, @NonNull LivingEntity entity) {
        EntityAttachAccessoryDataEvent.BUS.post(new EntityAttachAccessoryDataEvent(data, entity));
    }

    @Override
    public void menuExtensionAddSlotsPost(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                          @NonNull AccessoryData data) {
        MenuExtensionAddSlotsEvent.Post.BUS.post(new MenuExtensionAddSlotsEvent.Post(extension, adder, data));
    }

    @Override
    public boolean menuExtensionAddSlotsPre(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                            @NonNull AccessoryData data) {
        return MenuExtensionAddSlotsEvent.Pre.BUS.post(new MenuExtensionAddSlotsEvent.Pre(extension, adder, data));
    }

    @Override
    public @NonNull AccessorySlot menuExtensionCreateSlot(@NonNull WrappedAccessoryMenuExtension<?> extension, int index, int x, int y,
                                                          @NonNull AccessorySlot original) {
        return MenuExtensionCreateSlotEvent.BUS.fire(new MenuExtensionCreateSlotEvent(extension, index, x, y, original)).returnValue;
    }

    @Override
    public boolean menuExtensionIsVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return MenuExtensionIsVisibleEvent.BUS.fire(new MenuExtensionIsVisibleEvent(extension, original)).returnValue;
    }

    @Override
    public boolean menuExtensionSetVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return MenuExtensionSetVisibleEvent.BUS.fire(new MenuExtensionSetVisibleEvent(extension, original)).returnValue;
    }
}
