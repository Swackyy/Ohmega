package net.novatores.ohmega.api.common.dataattachment;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.init.OhmegaDataComponents;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import net.novatores.ohmega.api.common.menu.AccessoryMenus;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.IAccessoryMenu;
import net.novatores.ohmega.api.common.network.OhmegaNetworking;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncSlotsPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

/**
 * Storage holder for accessory-related data, attachable for any {@link LivingEntity}
 * @apiNote Many functions here automatically synchronise their calls to the client, and as such, only one (server) invocation is needed
 */
public final class AccessoryData {
    public static final @NonNull HashSet<LivingEntity> DEFAULT_TRACKERS = new HashSet<>();

    public static final @NonNull MapCodec<AccessoryData> MAP_CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
            Codec.BOOL.fieldOf("trackingDefault").forGetter(AccessoryData::isTrackingDefault),
            AccessoryDataEntry.ARRAY_LIST_CODEC.fieldOf("entries").forGetter(AccessoryData::getEntries)
    ).apply(builder, AccessoryData::new));

    public static final @NonNull Codec<AccessoryData> CODEC = MAP_CODEC.codec();

    public static final @NonNull StreamCodec<RegistryFriendlyByteBuf, AccessoryData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, AccessoryData::isTrackingDefault,
            AccessoryDataEntry.ARRAY_LIST_STREAM_CODEC, AccessoryData::getEntries,
            AccessoryData::new);

    private MutableBoolean trackingDefault;
    private @NonNull ArrayList<@NonNull AccessoryDataEntry> entries;
    private long tickIndex = 0;
    private ImmutableList<AccessoryType> typesCache;

    private AccessoryData(boolean trackingDefault, @NonNull ArrayList<@NonNull AccessoryDataEntry> entries) {
        this.trackingDefault = new MutableBoolean(trackingDefault);
        this.entries = entries;

        ImmutableList.Builder<AccessoryType> builder = ImmutableList.builderWithExpectedSize(entries.size());

        for (AccessoryDataEntry entry : entries) {
            builder.add(entry.getType());
        }

        this.typesCache = builder.build();
    }

    @ApiStatus.Internal
    public AccessoryData() {
        List<AccessoryType> types = OhmegaServerConfig.getDefaultSlotTypes();
        int size = types.size();
        ArrayList<AccessoryDataEntry> entries = new ArrayList<>(size);

        for (AccessoryType type : types) {
            entries.add(new AccessoryDataEntry(type, AccessoryContext.ATTACH));
        }

        this(true, entries);
    }

    @Override
    public String toString() {
        int size = size();
        StringBuilder builder = new StringBuilder().append("AccessoryData").append('{');

        for (int i = 0; i < size; i++) {
            if (i != 0) {
                builder.append(", ");
            }

            builder.append(entries.get(i));
        }

        return builder.append('}').toString();
    }

    /**
     * Get the amount of items supported by this storage instance
     * @return the number of {@link AccessoryDataEntry} held
     */
    public int size() {
        return entries.size();
    }

    /**
     * Check if this instance holds no entries
     */
    public boolean isEmpty() {
        return entries.isEmpty();
    }

    /**
     * Get a specific entry at the given instance
     * @param index slot index for the desired entry
     * @return the {@link AccessoryDataEntry} at the given {@code index}
     */
    public @NonNull AccessoryDataEntry getEntry(int index) {
        return entries.get(index);
    }

    /**
     * Retrieve all stored entries
     * @return all {@link AccessoryDataEntry} instances held by this data instance
     */
    public @NonNull ArrayList<AccessoryDataEntry> getEntries() {
        return entries;
    }

    /**
     * Retrieve the cached list of {@link AccessoryType}s, rebuilt when slots are changed automatically
     * @return the cached {@link AccessoryType}s held by the {@link #entries}
     */
    public ImmutableList<AccessoryType> getTypes() {
        return typesCache;
    }


    /**
     * Find the first {@link ItemStack} of a certain item
     * @param item the item to find
     * @return the found matching {@link ItemStack}, or else {@link ItemStack#EMPTY}
     */
    public @NonNull ItemStack getStack(@NonNull Item item) {
        for (AccessoryDataEntry entry : getEntries()) {
            ItemStack stack = entry.getStack();

            if (stack.getItem() == item) {
                return stack;
            }
        }

        return ItemStack.EMPTY;
    }

    /**
     * Check if an entity is wearing a certain {@link Item} in an accessory slot
     * @param item the item to find
     * @return {@code true} if found, {@code false} otherwise
     */
    public boolean hasAccessory(@NonNull Item item) {
        for (AccessoryDataEntry entry : getEntries()) {
            if (entry.getStack().getItem() == item) {
                return true;
            }
        }

        return false;
    }

    /**
     * Retrieve all of the {@link ItemStack}s in an entity's accessory inventory that match a given filter
     * @param filter A predicate filter to allow or deny elements from the returned list
     * @return every matching {@link ItemStack} in the entity's accessory inventory
     * @apiNote This operation destroys the CPU caching and annoys the GC,
     * which can build up to create a noticeable performance impact if called frequently.
     * If possible, either do not use this method, or cache its result and invoke it as few times as possible
     */
    public @NonNull List<ItemStack> getStacksFiltered(@NonNull Predicate<ItemStack> filter) {
        List<ItemStack> filteredStacks = new ArrayList<>(size());

        for (AccessoryDataEntry entry : getEntries()) {
            ItemStack stack = entry.getStack();

            if (filter.test(stack)) {
                filteredStacks.add(stack);
            }
        }

        return filteredStacks;
    }

    /**
     * Checks if two accessories are compatible with each other by testing both ways
     * @param first one accessory {@link ItemStack}
     * @param second a second accessory {@link ItemStack}
     * @return {@code true} if both are compatible with each other, {@code false} otherwise
     */
    public static boolean compatibleWith(@NonNull ItemStack first, @NonNull ItemStack second) {
        if (!first.isEmpty() && !second.isEmpty()) {
            Accessory firstAccessory = Accessories.get(first.getItem());

            if (firstAccessory != null) {
                Accessory secondAccessory = Accessories.get(second.getItem());

                if (secondAccessory != null) {
                    return firstAccessory.compatibleWith(first, second) && secondAccessory.compatibleWith(second, first);
                }
            }

            return false;
        }

        return true;
    }

    /**
     * Checks if an accessory is able to be worn, testing the target accessory {@link ItemStack} against every other worn accessory
     * @param stack accessory {@link ItemStack} to test against every other accessory currently worn by the entity
     * @return {@code true} if the target accessory is compatible with every other worn accessory, {@code false} otherwise
     */
    // todo: evaluate if this should check the index it is trying to place into or not
    public boolean compatibleWith(@NonNull ItemStack stack) {
        for (AccessoryDataEntry entry : getEntries()) {
            ItemStack other = entry.getStack();

            if (!compatibleWith(stack, other))  {
                return false;
            }
        }

        return true;
    }

    /**
     * Finds the first open index of the accessory slots
     * @param type {@link AccessoryType} of index to find
     * @return index of the first open index matching the type, or {@code -1} if none is found
     */
    public int getFirstOpenSlot(@NonNull AccessoryType type) {
        int size = size();

        for (int i = 0; i < size; i++) {
            AccessoryDataEntry entry = getEntry(i);

            if (entry.getType().equals(type) && !entry.getStack().isEmpty()) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Used when trying to equip an accessory via right-clicking the held item.
     * This will swap items with another already in an accessory slot if the already equipped item matches the passed {@code stack}'s item
     * @param player {@link Player} to equip the accessory on
     * @param stack the right-clicked held {@link ItemStack}
     * @return {@link InteractionResult#SUCCESS} if equipped successfully, else {@link InteractionResult#PASS}
     * @apiNote This does not verify that the provided {@link ItemStack} is an accessory, you must do that prior to calling instead
     */
    public @NonNull InteractionResult tryEquipOrSwap(@NonNull Player player, @NonNull ItemStack stack) {
        int size = size();
        Item item = stack.getItem();
        AccessoryType type = Accessories.getType(player, item);
        int index = -1;

        for (int i = 0; i < size; i++) {
            AccessoryDataEntry entry = getEntry(i);

            if (entry.getType().equals(type)) {
                ItemStack entryStack = entry.getStack();

                if (entryStack.isEmpty()) {
                    index = i;
                } else {
                    if (entryStack.is(item)) {
                        index = i;
                        break;
                    }

                    if (index == -1) {
                        index = i;
                    }
                }
            }
        }

        if (index >= 0) {
            AccessoryDataEntry entry = getEntry(index);
            ItemStack previousStack = entry.setStack(player, stack.copyWithCount(1), index, AccessoryContext.USE_HELD);

            if (previousStack != null) {
                int originalCount = stack.getCount();
                stack.consume(1, player);

                if (!player.level().isClientSide()) {
                    player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
                }

                if (originalCount <= 1) {
                    return InteractionResult.SUCCESS.heldItemTransformedTo(previousStack);
                } else {
                    if (!player.getInventory().add(previousStack)) {
                        player.drop(previousStack, false);
                    }

                    return InteractionResult.SUCCESS.heldItemTransformedTo(stack);
                }
            }
        }

        return InteractionResult.PASS;
    }

    /**
     * Called internally when attaching this data storage to the target entity, only necessary for players
     * @param entity the {@link LivingEntity} the data is being attached to
     */
    public void onAttach(@NonNull LivingEntity entity) {
        int size = size();

        for (int i = 0; i < size; i++) {
            AccessoryDataEntry entry = entries.get(i);
            ItemStack stack = entry.getStack();

            if (OhmegaDataComponents.isActive(stack)) {
                entry.doEquip(entity, stack, i, AccessoryContext.ATTACH);
            }
        }

        if (!entity.level().isClientSide()) {
            if (isTrackingDefault()) {
                DEFAULT_TRACKERS.add(entity);

                if (!typesCache.equals(OhmegaServerConfig.getDefaultSlotTypes())) {
                    defaultSlots(entity, AccessoryContext.ATTACH);
                }
            }
        }

        if (entity instanceof ServerPlayer player && player.inventoryMenu instanceof IAccessoryMenu accessoryMenu) {
            ArrayList<@NonNull AccessorySlot> slots = accessoryMenu.getSlots();
            int startIndex;

            if (slots != null && !slots.isEmpty()) {
                startIndex = slots.getFirst().index;
            } else {
                startIndex = 0;
            }

            OhmegaNetworking.sendS2C(player, new SyncDataPacket(player.getId(), this, startIndex));
        }

        OhmegaHooks.entityAttachAccessoryData(this, entity);
    }

    /**
     * Called at the end of the provided entity's {@link Entity#tick()}
     * @param entity the ticking entity to which this storage instance is attached
     */
    public void tick(@NonNull LivingEntity entity) {
        int size = size();

        if (size > 0) {
            // Server only variables
            ServerLevel level;
            IntList indexes = null;
            List<ItemStack> stacks = null;

            if (entity.level() instanceof ServerLevel serverLevel) {
                level = serverLevel;
            } else {
                level = null;
            }

            for (int i = 0; i < size; i++) {
                ItemStack stack = entries.get(i).getStack();

                if (!stack.isEmpty()) {
                    Item item = stack.getItem();
                    Accessory accessory = Accessories.get(item);

                    if (accessory != null) {
                        if (accessory.shouldPreferInventoryTick(stack)) {
                            if (level != null) {
                                item.inventoryTick(stack, level, entity, null);
                            }
                        } else {
                            accessory.accessoryTick(stack, entity);
                        }

                        if (level != null && accessory.shouldAutoSync(stack) && tickIndex > 0) {
                            byte interval = accessory.autoSyncTickInterval(stack);

                            if (interval != 0 && tickIndex % interval == 0) {
                                if (indexes == null) {
                                    indexes = new IntArrayList(size);
                                    stacks = new ArrayList<>(size);
                                }

                                indexes.add(i);
                                stacks.add(stack);
                            }
                        }
                    }
                }
            }

            if (indexes != null) {
                sendPacketToAll(level, new SyncStacksPacket(entity.getId(), indexes.toIntArray(), stacks, true));
            }
        }

        tickIndex++;
    }

    /**
     * Synchronise the requested data stored on the server with this instance with all clients
     * @param entity the entity that this data instance belongs to
     * @param indexes the indexes to synchronise
     * @param stacks the matching {@link ItemStack}s to synchronise as, corresponding to the {@code indexes}
     */
    public void trySendSync(@NonNull LivingEntity entity, int[] indexes, @NonNull List<ItemStack> stacks) {
        if (entity.level() instanceof ServerLevel level) {
            for (ServerPlayer receiver : level.players()) {
                OhmegaNetworking.sendS2C(receiver, new SyncStacksPacket(entity.getId(), indexes, stacks, true));
            }
        }
    }

    /**
     * Set multiple {@link ItemStack}s in the provided indexes
     * @param entity the entity that this data instance belongs to
     * @param indexes slot indexes relative to the accessory extension to set in
     * @param stacks the {@link ItemStack}s to set as matching the provided slot indexes
     * @param context the context surrounding this set invocation
     * @param forceOnEquip {@code true} if {@link IAccessory#onEquip(ItemStack, LivingEntity, AccessoryContext)} should be force-called, {@code false} otherwise
     */
    public void setStacks(@NonNull LivingEntity entity, int[] indexes, @NonNull List<ItemStack> stacks, @NonNull AccessoryContext context, boolean forceOnEquip) {
        int size = indexes.length;

        for (int i = 0; i < size; i++) {
            int index = indexes[i];

            if (index < size()) {
                entries.get(index).setStack(entity, stacks.get(i), index, context, true, forceOnEquip);
            }
        }

        trySendSync(entity, indexes, stacks);
    }

    /**
     * Sets all the {@link ItemStack}s in the given range to the provided new {@link ItemStack}s
     * @param entity the entity that this data instance belongs to
     * @param minIndex minimum index to set in
     * @param maxIndex maximum index to set in, exclusive
     * @param allStacks the stacks corresponding to the index range to set as
     * @param context the context surrounding this set invocation
     * @param forceOnEquip {@code true} if {@link IAccessory#onEquip(ItemStack, LivingEntity, AccessoryContext)} should be force-called, {@code false} otherwise
     */
    public void setStacksRange(@NonNull LivingEntity entity, int minIndex, int maxIndex, @NonNull List<ItemStack> allStacks, @NonNull AccessoryContext context, boolean forceOnEquip) {
        int size = maxIndex - minIndex;
        int[] indexes = new int[size];
        List<ItemStack> stacks = new ArrayList<>(size);
        int cursor = 0;

        for (int i = minIndex; i < maxIndex; i++) {
            indexes[cursor] = i;
            stacks.add(cursor++, allStacks.get(i));
        }

        setStacks(entity, indexes, stacks, context, forceOnEquip);
    }

    /**
     * Remove all items matching a given filter up to a maximum amount
     * @param entity the entity that this data instance belongs to
     * @param filter the predicate to test against every {@link ItemStack} removal candidate
     * @param max the maximum number of items to remove (cumulative)
     * @param context the context surrounding this invocation
     * @return the total number of items cleared
     */
    public int clearMatchingItems(@NonNull LivingEntity entity, @Nullable Predicate<ItemStack> filter, int max, @NonNull AccessoryContext context) {
        int size = size();
        int removed = 0;
        IntList indexes = new IntArrayList();

        for (int i = 0; i < size && (max < 0 || removed < max); i++) {
            AccessoryDataEntry entry = entries.get(i);
            ItemStack stack = entry.getStack();

            if (filter == null || filter.test(stack)) {
                int count = stack.count();
                int toRemoveCurrentStack;

                if (max < 0) {
                    toRemoveCurrentStack = count;
                } else {
                    toRemoveCurrentStack = Math.clamp(max - removed, 0, count);
                }

                if (max < 0 || removed + count <= toRemoveCurrentStack) {
                    entry.doUnequip(entity, context);
                    indexes.add(i);
                }

                stack.shrink(toRemoveCurrentStack);

                removed += toRemoveCurrentStack;
            }
        }

        int count = indexes.size();
        List<ItemStack> stacks = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            stacks.add(ItemStack.EMPTY);
        }

        trySendSync(entity, indexes.toIntArray(), stacks);
        return removed;
    }

    /**
     * Mirrors another {@link AccessoryData}'s stored data with this instance, this does not call any {@link IAccessory} methods.
     * This is a shallow copy, use {@link #copyFrom(AccessoryData)} for a deep copy
     * @param other the other instance to mirror with
     */
    public void mirror(@NonNull AccessoryData other) {
        trackingDefault = other.trackingDefault;
        entries = other.entries;
    }

    /**
     * Copies from another {@link AccessoryData}'s stored data into this instance, this does not call any {@link IAccessory} methods.
     * This is a deep copy, use {@link #mirror(AccessoryData)} for a shallow copy
     * @param other the other instance to copy from
     */
    public void copyFrom(@NonNull AccessoryData other) {
        trackingDefault.setValue(other.trackingDefault.booleanValue());
        ArrayList<@NonNull AccessoryDataEntry> otherEntries = other.entries;

        int size = otherEntries.size();
        entries = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            entries.add(otherEntries.get(i).copy());
        }
    }

    /**
     * Copies from another {@link AccessoryData}'s stored data into this instance, calling relevant {@link IAccessory} methods.
     * This is a deep copy, use {@link #mirror(AccessoryData)} for a shallow copy
     * @param entity the entity that this data instance belongs to
     * @param other the other instance to copy from
     * @param context the context surrounding this invocation
     */
    public void copyFrom(@NonNull LivingEntity entity, @NonNull AccessoryData other, @NonNull AccessoryContext context) {
        trackingDefault.setValue(other.trackingDefault.booleanValue());
        ArrayList<@NonNull AccessoryDataEntry> otherEntries = other.entries;

        int newSize = otherEntries.size();
        ServerPlayer player;

        if (entity instanceof ServerPlayer serverPlayer) {
            player = serverPlayer;
        } else {
            player = null;
        }

        ArrayList<@NonNull AccessoryDataEntry> newEntries = new ArrayList<>(newSize);

        for (int i = 0; i < newSize; i++) {
            ItemStack oldStack;

            if (entries.size() > i) {
                oldStack = entries.get(i).getStack();
            } else {
                oldStack = ItemStack.EMPTY;
            }

            AccessoryDataEntry newEntry = otherEntries.get(i).copy();

            if (!ItemStack.matches(oldStack, newEntry.getStack())) {
                AccessoryDataEntry.doUnequip(entity, oldStack, context);
                newEntry.doEquip(entity, newEntry.getStack(), i, context);

                if (player != null) {
                    newEntry.onChanged(player);
                }
            }

            newEntries.add(newEntry);
        }

        int oldSize = entries.size();

        for (int i = newSize; i < oldSize; i++) {
            AccessoryDataEntry entry = entries.get(i);

            entry.doUnequip(entity, context);

            if (player != null) {
                entry.onChanged(player);
            }
        }

        entries = newEntries;
    }

    /**
     * Checks whether this data instance is tracking the default accessory slots
     * @return {@code true} if we are tracking the default accessory slots, {@code false} otherwise
     */
    public boolean isTrackingDefault() {
        return trackingDefault.booleanValue();
    }

    /**
     * Untracks this data instance from the default accessory slots, making it change independently to them
     * @param entity the {@link LivingEntity} this data instance is attached to
     */
    public void untrackDefault(LivingEntity entity) {
        DEFAULT_TRACKERS.remove(entity);
        trackingDefault.setFalse();
    }

    private void resetSlotIndexDataComponents() {
        int size = size();

        for (int i = 0; i < size; i++) {
            entries.get(i).getStack().set(OhmegaDataComponents.getSlotIndex(), i);
        }
    }

    private void onMutateSlots(LivingEntity entity) {
        ImmutableList.Builder<AccessoryType> builder = ImmutableList.builderWithExpectedSize(entries.size());

        for (AccessoryDataEntry entry : entries) {
            builder.add(entry.getType());
        }

        typesCache = builder.build();

        AccessoryMenus.tryRebuildSlots(entity);
    }

    private void sendPacketToAll(@NonNull ServerLevel level, @NonNull CustomPacketPayload packet) {
        for (ServerPlayer player : level.players()) {
            OhmegaNetworking.sendS2C(player, packet);
        }
    }

    /**
     * Removes slots from this data instance matching an optionally provided filter and up to a given maximum.
     * Functionally equivalent to an inversely-traversing {@link #removeSlots(LivingEntity, int, int, Predicate, AccessoryContext)}
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param filter the filter for removals, or {@code null} to not filter by type
     * @param max the maximum amount of slots to remove, or {@code -1} to unlimit it
     * @param context the context surrounding this invocation
     * @return the number of slots cleared
     * @apiNote This traverses the {@link #entries} list and subsequently removes entries in reverse order
     */
    public int clearSlots(@NonNull LivingEntity entity, @Nullable BiPredicate<@NonNull AccessoryType, @NonNull AccessoryContext> filter, int max, @NonNull AccessoryContext context) {
        untrackDefault(entity);

        int count;
        IntArrayList list = new IntArrayList();
        SyncSlotsPacket packet;

        if (filter == null) {
            if (max < 0) {
                count = size();

                for (AccessoryDataEntry entry : entries) {
                    entry.moveOrDropStack(entity, context);
                }

                entries.clear();

                packet = new SyncSlotsPacket(
                        entity.getId(),
                        SyncSlotsPacket.Action.CLEAR_ALL,
                        ArrayUtils.EMPTY_INT_ARRAY,
                        Optional.empty(),
                        context);
            } else {
                count = 0;

                for (int i = size() - 1; i >= 0 && count < max; i--) {
                    count++;

                    entries.remove(i).moveOrDropStack(entity, context);
                }

                resetSlotIndexDataComponents();

                packet = new SyncSlotsPacket(
                        entity.getId(),
                        SyncSlotsPacket.Action.CLEAR,
                        new int[]{max},
                        Optional.empty(),
                        context);
            }
        } else {
            count = 0;

            for (int i = size() - 1; i >= 0 && (count < max || max < 0); i--) {
                AccessoryDataEntry entry = entries.get(i);

                if (filter.test(entry.getType(), entry.getContext())) {
                    count++;

                    entries.remove(i).moveOrDropStack(entity, context);
                    list.add(i);
                }
            }

            resetSlotIndexDataComponents();

            packet = new SyncSlotsPacket(
                    entity.getId(),
                    SyncSlotsPacket.Action.REMOVE,
                    list.toIntArray(),
                    Optional.empty(),
                    context);
        }

        onMutateSlots(entity);

        if (entity.level() instanceof ServerLevel level) {
            sendPacketToAll(level, packet);
        }

        return count;
    }

    /**
     * Resets the slots to the default value (controlled by server config) and enables default slot tracking
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param context the context surrounding this invocation
     */
    public void defaultSlots(@NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        trackingDefault.setTrue();

        if (!entity.level().isClientSide()) {
            DEFAULT_TRACKERS.add(entity);
        }

        AccessoryData newData = new AccessoryData();
        int newSize = newData.size();
        int size = size();

        for (int i = 0; i < newSize; i++) {
            AccessoryDataEntry newEntry = newData.getEntry(i);

            if (i < size) {
                entries.get(i).setType(entity, newEntry.getType(), context);
            } else {
                entries.add(newEntry);
            }
        }

        for (int i = size() - 1; i >= newSize; i--) {
            entries.remove(i).moveOrDropStack(entity, context);
        }

        onMutateSlots(entity);

        if (entity.level() instanceof ServerLevel level) {
            sendPacketToAll(level, new SyncSlotsPacket(
                    entity.getId(),
                    SyncSlotsPacket.Action.DEFAULT,
                    ArrayUtils.EMPTY_INT_ARRAY,
                    Optional.empty(),
                    context));
        }
    }

    /**
     * Inherits accessory slots between a given range from another {@link LivingEntity}, does not track
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param other the other {@link LivingEntity} to inherit slots from
     * @param min the minimum slot index to inherit from
     * @param max the maximum slot index to inherit from, exclusive, or {@code -1} to unlimit
     * @param context the context surrounding this invocation
     */
    public void inheritSlots(@NonNull LivingEntity entity, @NonNull LivingEntity other, int min, int max, @NonNull AccessoryContext context) {
        untrackDefault(entity);

        AccessoryData otherData = OhmegaDataAttachments.getData(other);
        int otherSize = otherData.size();

        if (max < 0) {
            entries.ensureCapacity(otherSize);
        } else {
            entries.ensureCapacity(max);
        }

        int size = size();

        for (int i = min; i < otherSize && (i <= max || max < 0); i++) {
            if (size > i) {
                entries.get(i).setType(entity, otherData.getEntry(i).getType(), context);
            } else {
                entries.add(new AccessoryDataEntry(otherData.getEntry(i).getType(), context));
            }
        }

        onMutateSlots(entity);

        if (entity.level() instanceof ServerLevel level) {
            sendPacketToAll(level, new SyncSlotsPacket(
                    entity.getId(),
                    SyncSlotsPacket.Action.INHERIT,
                    new int[]{other.getId(), min, max},
                    Optional.empty(),
                    context));
        }
    }

    /**
     * Inserts the provided number slots of the given type at the provided index
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param index the slot index to begin inserting at
     * @param type the {@link AccessoryType} of the slots to insert
     * @param amount the number of slots to insert
     * @param context the context surrounding this invocation
     */
    public void insertSlots(@NonNull LivingEntity entity, int index, @NonNull AccessoryType type, int amount, @NonNull AccessoryContext context) {
        untrackDefault(entity);

        int size = size();
        boolean flag = index != size;

        entries.ensureCapacity(size + amount);

        for (int i = 0; i < amount; i++) {
            int entryIndex = index + i;

            entries.add(entryIndex, new AccessoryDataEntry(type, context));
        }

        if (flag) {
            resetSlotIndexDataComponents();
        }

        onMutateSlots(entity);

        if (entity.level() instanceof ServerLevel level) {
            sendPacketToAll(level, new SyncSlotsPacket(
                    entity.getId(),
                    SyncSlotsPacket.Action.INSERT,
                    new int[]{index, amount},
                    Optional.of(type),
                    context));
        }
    }

    /**
     * Adds the provided number of slots of the given type at the end of the slot list
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param type the {@link AccessoryType} of the slots to insert
     * @param amount the number of slots to insert
     * @param context the context surrounding this invocation
     * @apiNote Internally this is just a {@link #insertSlots(LivingEntity, int, AccessoryType, int, AccessoryContext)} call,
     * with the {@code index} parameter passed as {@link #size()}
     */
    public void addSlots(@NonNull LivingEntity entity, @NonNull AccessoryType type, int amount, @NonNull AccessoryContext context) {
        insertSlots(entity, size(), type, amount, context);
    }

    /**
     * Removes a give number of slots starting from the given index, matching an optionally provided filter
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param index the index at which removals should begin
     * @param amount the number of slots to remove
     * @param filter the filter for removals
     * @param context the context surrounding this invocation
     * @return the number of slots removed
     */
    public int removeSlots(@NonNull LivingEntity entity, int index, int amount, @Nullable Predicate<AccessoryType> filter, @NonNull AccessoryContext context) {
        untrackDefault(entity);

        int size = size();
        int count = 0;
        IntArrayList list = new IntArrayList(Math.min(amount, size - index));

        for (int i = Math.min(index + amount, size) - 1; i >= index && count < amount; i--) {
            if (filter == null || filter.test(entries.get(i).getType())) {
                count++;

                entries.remove(i).moveOrDropStack(entity, context);
                list.add(i);
            }
        }

        resetSlotIndexDataComponents();
        onMutateSlots(entity);

        if (entity.level() instanceof ServerLevel level) {
            sendPacketToAll(level, new SyncSlotsPacket(
                    entity.getId(),
                    SyncSlotsPacket.Action.REMOVE,
                    list.toIntArray(),
                    Optional.empty(),
                    context));
        }

        return count;
    }

    /**
     * Removes the provided slots corresponding to the given indexes.
     * This version should really only be used internally for synchronisation, but it is still publicly accessible nonetheless
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param indexes an array of slot indexes to remove
     * @param context the context surrounding this invocation
     * @apiNote removes slots in reverse order, and as such this assumes that the {@code indexes} parameter will be a sorted array.
     * Providing a non-sorted array may lead to unexpected behaviour and index exception throws
     */
    public void removeSlots(@NonNull LivingEntity entity, int @NonNull [] indexes, @NonNull AccessoryContext context) {
        untrackDefault(entity);

        for (int i = indexes.length - 1; i >= 0; i--) {
            int index = indexes[i];

            entries.remove(index).moveOrDropStack(entity, context);
        }

        resetSlotIndexDataComponents();
        onMutateSlots(entity);

        if (entity.level() instanceof ServerLevel level) {
            sendPacketToAll(level, new SyncSlotsPacket(
                    entity.getId(),
                    SyncSlotsPacket.Action.REMOVE,
                    indexes,
                    Optional.empty(),
                    context));
        }
    }

    /**
     * Sets the {@link AccessoryType} of slots from a given index to a given maximum to the provided new type
     * @param entity the {@link LivingEntity} this data instance is attached to
     * @param index the index at which setting should begin
     * @param type the new {@link AccessoryType} to set the slots' types as
     * @param max the maximum index to set the slots' types as, exclusive
     * @param context the context surrounding this invocation
     */
    public void setSlots(@NonNull LivingEntity entity, int index, @NonNull AccessoryType type, int max, @NonNull AccessoryContext context) {
        untrackDefault(entity);

        for (int i = index; i <= max; i++) {
            entries.get(i).setType(entity, type, context);
        }

        onMutateSlots(entity);

        if (entity.level() instanceof ServerLevel level) {
            sendPacketToAll(level, new SyncSlotsPacket(
                    entity.getId(),
                    SyncSlotsPacket.Action.SET,
                    new int[]{index, max},
                    Optional.of(type),
                    context));
        }
    }

    /**
     * Utility function to add attribute modifiers to a {@link LivingEntity}
     * @param entity {@link LivingEntity} to add/remove modifiers to/from
     * @param modifiers to add or remove
     * @param add if {@code true}, will add the attribute modifiers to the {@link LivingEntity},
     * if {@code false} existing ones will be removed
     */
    public static void changeModifiers(@NonNull LivingEntity entity, @Nullable ItemAttributeModifiers modifiers, boolean add) {
        if (modifiers != null) {
            for (ItemAttributeModifiers.Entry entry : modifiers.modifiers()) {
                AttributeInstance attribute = entity.getAttribute(entry.attribute());

                if (attribute != null) {
                    if (add) {
                        if (!attribute.hasModifier(entry.modifier().id())) {
                            attribute.addTransientModifier(entry.modifier());
                        }
                    } else {
                        attribute.removeModifier(entry.modifier());
                    }
                }
            }
        }
    }

    /**
     * Sets the active state of an accessory item.
     * @param entity the entity wearing (or going to equip) the accessory
     * @param index the slot index that the {@link ItemStack} is in
     * @param stack {@link ItemStack} to set active state of
     * @param value {@code true} if active, {@code false} if inactive
     */
    public void setActive(@NonNull LivingEntity entity, int index, @NonNull ItemStack stack, boolean value) {
        stack.set(OhmegaDataComponents.getActive(), value);

        if (value) {
            ItemAttributeModifiers modifiers = getEntry(index).getType().getAttributeModifiers().getActive();

            stack.set(OhmegaDataComponents.getSlotActiveModifiers(), modifiers);
            changeModifiers(entity, modifiers, true);
        } else {
            changeModifiers(entity, stack.get(OhmegaDataComponents.getSlotActiveModifiers()), false);
        }

        changeModifiers(entity, stack.get(OhmegaDataComponents.getAccessoryActiveModifiers()), value);
    }

    /**
     * Sets the active state of an accessory item.
     * Slot index is inferred by the data component automatically stored on the {@link ItemStack}
     * @param entity the entity wearing (or going to equip) the accessory
     * @param stack {@link ItemStack} to set active state of
     * @param value {@code true} if active, {@code false} if inactive
     */
    public void setActive(@NonNull LivingEntity entity, @NonNull ItemStack stack, boolean value) {
        setActive(entity, OhmegaDataComponents.getSlotIndex(stack), stack, value);
    }
}
