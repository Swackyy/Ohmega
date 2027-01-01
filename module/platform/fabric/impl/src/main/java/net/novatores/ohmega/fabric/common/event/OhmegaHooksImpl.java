package net.novatores.ohmega.fabric.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.fabric.api.common.event.AccessoriesBindEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoriesOverrideTypesEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoriesRegisterTypesEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryAllowWalkOnPowderSnowEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryAutoSyncTickIntervalEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryCanEquipEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryCanUnequipEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryCompatibleWithEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryGetEquipSoundEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryGetMobVisibilityMultiplierEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryIsPiglinSafeEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnEquipEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnKeybindPressEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnKeybindReleaseEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnUnequipEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryShouldPreferInventoryTickEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryShouldPreferVanillaUseEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryShouldAutoSyncEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryShouldDropOnDeathEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryTickEvent;
import net.novatores.ohmega.fabric.api.common.event.EntityAttachAccessoryDataEvent;
import net.novatores.ohmega.fabric.api.common.event.MenuExtensionAddSlotsEvent;
import net.novatores.ohmega.fabric.api.common.event.MenuExtensionCreateSlotEvent;
import net.novatores.ohmega.fabric.api.common.event.MenuExtensionIsVisibleEvent;
import net.novatores.ohmega.fabric.api.common.event.MenuExtensionSetVisibleEvent;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.SoundData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;

@SuppressWarnings("unused")
public final class OhmegaHooksImpl implements OhmegaHooks.Service {
    @Override
    public void accessoriesBind() {
        AccessoriesBindEvent.EVENT.invoker().process();
    }

    @Override
    public @NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> accessoriesOverrideTypes() {
        Map<Item, BooleanObjectPair<AccessoryType>> map = new IdentityHashMap<>();

        AccessoriesOverrideTypesEvent.EVENT.invoker().process(map);
        return map;
    }

    @Override
    public @NonNull ArrayList<@NonNull AccessoryType> accessoriesRegisterTypes() {
        ArrayList<AccessoryType> list = new ArrayList<>();

        AccessoriesRegisterTypesEvent.EVENT.invoker().process(list);
        return list;
    }

    @Override
    public boolean accessoryAllowWalkOnPowderSnow(@NonNull ItemStack stack, boolean original) {
        return AccessoryAllowWalkOnPowderSnowEvent.EVENT.invoker().process(stack, original);
    }

    @Override
    public byte accessoryAutoSyncTickInterval(@NonNull ItemStack stack, byte original) {
        return AccessoryAutoSyncTickIntervalEvent.EVENT.invoker().process(stack, original);
    }

    @Override
    public boolean accessoryCanEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        return AccessoryCanEquipEvent.EVENT.invoker().process(stack, entity, context, original);
    }

    @Override
    public boolean accessoryCanUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context, boolean original) {
        return AccessoryCanUnequipEvent.EVENT.invoker().process(stack, entity, context, original);
    }

    @Override
    public boolean accessoryCompatibleWith(@NonNull ItemStack stack, @NonNull ItemStack other, boolean original) {
        return AccessoryCompatibleWithEvent.EVENT.invoker().process(stack, other, original);
    }

    @Override
    public SoundData accessoryGetEquipSound(@NonNull ItemStack stack, SoundData original) {
        return AccessoryGetEquipSoundEvent.EVENT.invoker().process(stack, original);
    }

    @Override
    public double accessoryGetMobVisibilityMultiplier(@NonNull ItemStack stack, Entity targetingEntity, double original) {
        return AccessoryGetMobVisibilityMultiplierEvent.EVENT.invoker().process(stack, targetingEntity, original);
    }

    @Override
    public boolean accessoryIsPiglinSafe(@NonNull ItemStack stack, boolean original) {
        return AccessoryIsPiglinSafeEvent.EVENT.invoker().process(stack, original);
    }

    @Override
    public boolean accessoryOnEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return AccessoryOnEquipEvent.EVENT.invoker().process(stack, entity, context);
    }

    @Override
    public @NonNull BooleanBooleanPair accessoryOnKeybindPress(@NonNull ItemStack stack, @NonNull Player player) {
        return AccessoryOnKeybindPressEvent.EVENT.invoker().process(stack, player);
    }

    @Override
    public @NonNull BooleanBooleanPair accessoryOnKeybindRelease(@NonNull ItemStack stack, @NonNull Player player) {
        return AccessoryOnKeybindReleaseEvent.EVENT.invoker().process(stack, player);
    }

    @Override
    public boolean accessoryOnUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return AccessoryOnUnequipEvent.EVENT.invoker().process(stack, entity, context);
    }

    @Override
    public boolean accessoryShouldAutoSync(@NonNull ItemStack stack, boolean original) {
        return AccessoryShouldAutoSyncEvent.EVENT.invoker().process(stack, original);
    }

    @Override
    public boolean accessoryShouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original) {
        return AccessoryShouldDropOnDeathEvent.EVENT.invoker().process(stack, entity, original);
    }

    @Override
    public boolean accessoryShouldPreferInventoryTick(@NonNull ItemStack stack, boolean original) {
        return AccessoryShouldPreferInventoryTickEvent.EVENT.invoker().process(stack, original);
    }

    @Override
    public boolean accessoryShouldPreferVanillaUse(@NonNull ItemStack stack, boolean original) {
        return AccessoryShouldPreferVanillaUseEvent.EVENT.invoker().process(stack, original);
    }

    @Override
    public void accessoryTickPost(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        AccessoryTickEvent.Post.EVENT.invoker().process(stack, entity);
    }

    @Override
    public boolean accessoryTickPre(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        return AccessoryTickEvent.Pre.EVENT.invoker().process(stack, entity);
    }

    @Override
    public void entityAttachAccessoryData(@NonNull AccessoryData data, @NonNull LivingEntity entity) {
        EntityAttachAccessoryDataEvent.EVENT.invoker().process(data, entity);
    }

    @Override
    public void menuExtensionAddSlotsPost(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                          @NonNull AccessoryData data) {
        MenuExtensionAddSlotsEvent.Post.EVENT.invoker().process(extension, adder, data);
    }

    @Override
    public boolean menuExtensionAddSlotsPre(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                            @NonNull AccessoryData data) {
        return MenuExtensionAddSlotsEvent.Pre.EVENT.invoker().process(extension, adder, data);
    }

    @Override
    public @NonNull AccessorySlot menuExtensionCreateSlot(@NonNull WrappedAccessoryMenuExtension<?> extension, int index, int x, int y,
                                                          @NonNull AccessorySlot original) {
        return MenuExtensionCreateSlotEvent.EVENT.invoker().process(extension, index, x, y, original);
    }

    @Override
    public boolean menuExtensionIsVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return MenuExtensionIsVisibleEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public boolean menuExtensionSetVisible(@NonNull WrappedAccessoryMenuExtension<?> extension, boolean original) {
        return MenuExtensionSetVisibleEvent.EVENT.invoker().process(extension, original);
    }
}
