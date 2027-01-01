package net.novatores.ohmega.neoforge.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.common.NeoForge;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.SoundData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import net.novatores.ohmega.neoforge.api.common.event.AccessoriesBindEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoriesOverrideTypesEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoriesRegisterTypesEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryAllowWalkOnPowderSnowEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryAutoSyncTickIntervalEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryCanEquipEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryCanUnequipEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryCompatibleWithEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryGetEquipSoundEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryGetMobVisibilityMultiplierEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryIsPiglinSafeEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryOnEquipEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryOnKeybindPressEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryOnKeybindReleaseEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryOnUnequipEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryShouldPreferInventoryTickEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryShouldPreferVanillaUseEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryShouldAutoSyncEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryShouldDropOnDeathEvent;
import net.novatores.ohmega.neoforge.api.common.event.AccessoryTickEvent;
import net.novatores.ohmega.neoforge.api.common.event.EntityAttachAccessoryDataEvent;
import net.novatores.ohmega.neoforge.api.common.event.MenuExtensionAddSlotsEvent;
import net.novatores.ohmega.neoforge.api.common.event.MenuExtensionCreateSlotEvent;
import net.novatores.ohmega.neoforge.api.common.event.MenuExtensionIsVisibleEvent;
import net.novatores.ohmega.neoforge.api.common.event.MenuExtensionSetVisibleEvent;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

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
        Map<Item, BooleanObjectPair<AccessoryType>> map = new IdentityHashMap<>();

        ModLoader.postEvent(new AccessoriesOverrideTypesEvent(map));
        return map;
    }

    @Override
    public @NonNull ArrayList<@NonNull AccessoryType> accessoriesRegisterTypes() {
        return NeoForge.EVENT_BUS.post(new AccessoriesRegisterTypesEvent(new ArrayList<>())).types;
    }

    @Override
    public boolean accessoryAllowWalkOnPowderSnow(@NonNull ItemStack stack, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryAllowWalkOnPowderSnowEvent(stack, original)).returnValue;
    }

    @Override
    public byte accessoryAutoSyncTickInterval(@NonNull ItemStack stack, byte original) {
        return NeoForge.EVENT_BUS.post(new AccessoryAutoSyncTickIntervalEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryCanEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryCanEquipEvent(stack, entity, context, original)).returnValue;
    }

    @Override
    public boolean accessoryCanUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryCanUnequipEvent(stack, entity, context, original)).returnValue;
    }

    @Override
    public boolean accessoryCompatibleWith(@NonNull ItemStack stack, @NonNull ItemStack other, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryCompatibleWithEvent(stack, other, original)).returnValue;
    }

    @Override
    public SoundData accessoryGetEquipSound(@NonNull ItemStack stack, @Nullable SoundData original) {
        return NeoForge.EVENT_BUS.post(new AccessoryGetEquipSoundEvent(stack, original)).returnValue;
    }

    @Override
    public double accessoryGetMobVisibilityMultiplier(@NonNull ItemStack stack, @Nullable Entity targetingEntity, double original) {
        return NeoForge.EVENT_BUS.post(new AccessoryGetMobVisibilityMultiplierEvent(stack, targetingEntity, original)).returnValue;
    }

    @Override
    public boolean accessoryIsPiglinSafe(@NonNull ItemStack stack, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryIsPiglinSafeEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryOnEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return NeoForge.EVENT_BUS.post(new AccessoryOnEquipEvent(stack, entity, context)).isCanceled();
    }

    @Override
    public @NonNull BooleanBooleanPair accessoryOnKeybindPress(@NonNull ItemStack stack, @NonNull Player player) {
        AccessoryOnKeybindPressEvent event = NeoForge.EVENT_BUS.post(new AccessoryOnKeybindPressEvent(stack, player));
        return BooleanBooleanPair.of(event.isCanceled(), event.shouldNotifyServer);
    }

    @Override
    public @NonNull BooleanBooleanPair accessoryOnKeybindRelease(@NonNull ItemStack stack, @NonNull Player player) {
        AccessoryOnKeybindReleaseEvent event = NeoForge.EVENT_BUS.post(new AccessoryOnKeybindReleaseEvent(stack, player));
        return BooleanBooleanPair.of(event.isCanceled(), event.shouldNotifyServer);
    }

    @Override
    public boolean accessoryOnUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return NeoForge.EVENT_BUS.post(new AccessoryOnUnequipEvent(stack, entity, context)).isCanceled();
    }

    @Override
    public boolean accessoryShouldAutoSync(@NonNull ItemStack stack, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryShouldAutoSyncEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryShouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryShouldDropOnDeathEvent(stack, entity, original)).returnValue;
    }

    @Override
    public boolean accessoryShouldPreferInventoryTick(@NonNull ItemStack stack, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryShouldPreferInventoryTickEvent(stack, original)).returnValue;
    }

    @Override
    public boolean accessoryShouldPreferVanillaUse(@NonNull ItemStack stack, boolean original) {
        return NeoForge.EVENT_BUS.post(new AccessoryShouldPreferVanillaUseEvent(stack, original)).returnValue;
    }

    @Override
    public void accessoryTickPost(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        NeoForge.EVENT_BUS.post(new AccessoryTickEvent.Post(stack, entity));
    }

    @Override
    public boolean accessoryTickPre(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        return NeoForge.EVENT_BUS.post(new AccessoryTickEvent.Pre(stack, entity)).isCanceled();
    }

    @Override
    public void entityAttachAccessoryData(@NonNull AccessoryData data, @NonNull LivingEntity entity) {
        NeoForge.EVENT_BUS.post(new EntityAttachAccessoryDataEvent(data, entity));
    }

    @Override
    public void menuExtensionAddSlotsPost(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                          @NonNull AccessoryData data) {
        NeoForge.EVENT_BUS.post(new MenuExtensionAddSlotsEvent.Post(extension, adder, data));
    }

    @Override
    public boolean menuExtensionAddSlotsPre(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                            @NonNull AccessoryData data) {
        return NeoForge.EVENT_BUS.post(new MenuExtensionAddSlotsEvent.Pre(extension, adder, data)).isCanceled();
    }

    @Override
    public @NonNull AccessorySlot menuExtensionCreateSlot(@NonNull WrappedAccessoryMenuExtension<?> extension, int index, int x, int y,
                                                          @NonNull AccessorySlot original) {
        return NeoForge.EVENT_BUS.post(new MenuExtensionCreateSlotEvent(extension, index, x, y, original)).returnValue;
    }

    @Override
    public boolean menuExtensionIsVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return NeoForge.EVENT_BUS.post(new MenuExtensionIsVisibleEvent(extension, original)).returnValue;
    }

    @Override
    public boolean menuExtensionSetVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return NeoForge.EVENT_BUS.post(new MenuExtensionSetVisibleEvent(extension, original)).returnValue;
    }
}
