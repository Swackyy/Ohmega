package net.novatores.ohmega.api.common.dataattachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.init.OhmegaCriteriaTriggers;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.init.OhmegaDataComponents;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import net.novatores.ohmega.api.common.item.SoundData;
import net.novatores.ohmega.api.common.network.OhmegaNetworking;
import net.novatores.ohmega.api.common.network.packet.c2s.SetHiddenPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

/**
 * A data holder for {@link AccessoryData} to ensure sizes remain uniform
 * @apiNote Holding a reference to this is not recommended, they may be reconstructed when needed and your references will be invalidated
 */
public final class AccessoryDataEntry {
    // To all reading the source code here, ignore this :)
    private static final UUID secretUuid = UUID.fromString("b21ab2f2-356d-4d0d-8ff2-38245bf2509d");

    public static final @NonNull Codec<AccessoryDataEntry> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            AccessoryType.CODEC.fieldOf("type").forGetter(inst -> inst.type),
            AccessoryContext.CODEC.fieldOf("context").orElse(AccessoryContext.UNKNOWN).forGetter(AccessoryDataEntry::getContext),
            ItemStack.OPTIONAL_CODEC.fieldOf("stack").forGetter(AccessoryDataEntry::getStack),
            Codec.BOOL.fieldOf("hidden").forGetter(AccessoryDataEntry::isHidden)
    ).apply(builder, AccessoryDataEntry::new));

    public static final @NonNull Codec<ArrayList<AccessoryDataEntry>> ARRAY_LIST_CODEC = CODEC.listOf().xmap(ArrayList::new, Function.identity());

    public static final @NonNull StreamCodec<RegistryFriendlyByteBuf, AccessoryDataEntry> STREAM_CODEC = StreamCodec.composite(
            AccessoryType.STREAM_CODEC, inst -> inst.type,
            AccessoryContext.STREAM_CODEC, AccessoryDataEntry::getContext,
            ItemStack.OPTIONAL_STREAM_CODEC, AccessoryDataEntry::getStack,
            ByteBufCodecs.BOOL, AccessoryDataEntry::isHidden,
            AccessoryDataEntry::new);

    public static final @NonNull StreamCodec<RegistryFriendlyByteBuf, ArrayList<AccessoryDataEntry>> ARRAY_LIST_STREAM_CODEC = ByteBufCodecs.collection(
            ArrayList::new,
            STREAM_CODEC);

    private @NonNull AccessoryType type;
    private final @NonNull AccessoryContext context;
    private @NonNull ItemStack stack;
    private boolean hidden;

    private AccessoryDataEntry(@NonNull AccessoryType type, @NonNull AccessoryContext context, @NonNull ItemStack stack, boolean hidden) {
        this.type = type;
        this.context = context;
        this.stack = stack;
        this.hidden = hidden;
    }

    AccessoryDataEntry(@NonNull AccessoryType type, @NonNull AccessoryContext context) {
        this(type, context, ItemStack.EMPTY, false);
    }

    @Override
    public String toString() {
        return "AccessoryDataEntry{type=" + type + ", stack=" + stack + '}';
    }

    /**
     * Retrieve the {@link AccessoryType} of this entry, corresponding to the accessory slot type
     * @return this entry's {@link AccessoryType}
     */
    public @NonNull AccessoryType getType() {
        if (OhmegaServerConfig.getData().disableAccessoryTypes().get()) {
            return AccessoryType.GENERIC.get();
        }

        return type;
    }

    /**
     * Retrieve the context surrounding the initial adding of this entry
     * @return the context surrounding adding this entry (persistent)
     */
    public @NonNull AccessoryContext getContext() {
        return context;
    }

    /**
     * Predicate function to assert validity of an {@link ItemStack} candidate to place it in a slot
     * @param entity the entity attempting to equip this item / this call is relevant towards
     * @param stack the {@link ItemStack} to check validity for
     * @param context the context surrounding this invocation
     * @return {@code true} if valid, {@code false} if invalid
     */
    public boolean isItemValid(@NonNull LivingEntity entity, @NonNull ItemStack stack, @NonNull AccessoryType type, @NonNull AccessoryContext context) {
        if (!stack.isEmpty()) {
            Item item = stack.getItem();
            Accessory accessory = Accessories.get(item);

            if (accessory != null && (OhmegaDataAttachments.getData(entity).compatibleWith(stack) || ItemStack.isSameItem(this.stack, stack))) {
                return Accessories.getType(entity, item).equals(type) && accessory.canEquip(stack, entity, context);
            }

            return false;
        }

        return true;
    }

    /**
     * Predicate function to assert validity of an {@link ItemStack} candidate to place it in a slot
     * @param entity the entity attempting to equip this item / this call is relevant towards
     * @param stack the {@link ItemStack} to check validity for
     * @param context the context surrounding this invocation
     * @return {@code true} if valid, {@code false} if invalid
     */
    public boolean isItemValid(@NonNull LivingEntity entity, @NonNull ItemStack stack, @NonNull AccessoryContext context) {
        return isItemValid(entity, stack, getType(), context);
    }

    /**
     * Attempts to move the {@link ItemStack} in the given index and return it to the entity's inventory if they are a player.
     * If the entity is not a player or the player's inventory could not add the item, it will drop in front of them
     * @param entity the entity that this entry belongs to
     * @param context the context surrounding this invocation
     */
    public void moveOrDropStack(@NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        if (!stack.isEmpty()) {
            doUnequip(entity, context);

            if (!(entity instanceof Player player) || !player.addItem(stack)) {
                entity.drop(stack, false, true);
            }
        }
    }

    /**
     * Sets this entry's {@link AccessoryType} to the given value and performs some extra operations to
     * @param entity the entity that this entry belongs to
     * @param type the {@link AccessoryType} which this entry will be set to
     * @param context the context surrounding this invocation
     * @apiNote This should probably not be getting called, but rather {@link AccessoryData#setSlots(LivingEntity, int, AccessoryType, int, AccessoryContext)}
     */
    public void setType(@NonNull LivingEntity entity, @NonNull AccessoryType type, @NonNull AccessoryContext context) {
        if (this.type != type && !isItemValid(entity, stack, type, context)) {
            moveOrDropStack(entity, context);
        }

        this.type = type;
    }

    /**
     * Retrieve the stored {@link ItemStack} in this entry
     * @return the stored {@link ItemStack}
     */
    public @NonNull ItemStack getStack() {
        return stack;
    }

    /**
     * Checks if the accessory held within this entry should be rendered, may be overridden as false by a server config value
     * @return {@code true} if rendering should be prevented for this entry, {@code false} to allow it to happen
     */
    public boolean isHidden() {
        return hidden;
    }

    /**
     * Sets the visibility of the accessory stored within this entry
     * @param value should be {@code true} if rendering should be prevented for this entry, {@code false} to allow it to happen
     */
    public void setHidden(boolean value) {
        hidden = value;
    }

    /**
     * Toggle this entry's hidden state
     * @param entity the entity that this entry belongs to
     * @param index the slot index of this data entry
     */
    public void toggleHidden(@NonNull LivingEntity entity, int index) {
        if (OhmegaServerConfig.getData().allowHideAccessories().get()) {
            hidden = !hidden;

            if (entity.level().isClientSide()) {
                OhmegaClientNetworking.sendC2S(new SetHiddenPacket(index, hidden));
            }
        }
    }

    /**
     * Perform necessary operations that occur when un-equipping an accessory
     * @param entity the entity un-equipping the accessory
     * @param stack the accessory's {@link ItemStack} representation being un-equipped
     * @param context the context surrounding this invocation
     */
    public static void doUnequip(@NonNull LivingEntity entity, @NonNull ItemStack stack, @NonNull AccessoryContext context) {
        if (!stack.isEmpty()) {
            Accessory accessory = Accessories.get(stack.getItem());

            if (accessory != null) {
                stack.remove(OhmegaDataComponents.getSlotIndex());
                AccessoryData.changeModifiers(entity, stack.get(DataComponents.ATTRIBUTE_MODIFIERS), false);
                accessory.onUnequip(stack, entity, context);
            }
        }
    }

    /**
     * Perform necessary operations that occur when un-equipping an accessory
     * @param entity the entity un-equipping the accessory
     * @param context the context surrounding this invocation
     * @apiNote This is just a shortcut to the {@code static} {@link #doUnequip(LivingEntity, ItemStack, AccessoryContext)} version
     */
    public void doUnequip(@NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        doUnequip(entity, stack, context);
    }

    /**
     * Called on stack changes, currently just used to invoke criteria triggers
     * @param player the player that has changed this entry
     */
    public void onChanged(ServerPlayer player) {
        CriteriaTriggers.INVENTORY_CHANGED.trigger(player, player.getInventory(), stack);
        OhmegaCriteriaTriggers.getAccessoryChange().trigger(player, stack);
    }

    /**
     * Perform necessary operations that occur when un-equipping an accessory
     * @param entity the entity un-equipping the accessory
     * @param stack the accessory's {@link ItemStack} representation being un-equipped
     * @param index the slot index of this data entry
     * @param context the context surrounding this invocation
     */
    public void doEquip(@NonNull LivingEntity entity, @NonNull ItemStack stack, int index, @NonNull AccessoryContext context) {
        if (!stack.isEmpty()) {
            Accessory accessory = Accessories.get(stack.getItem());

            if (accessory != null) {
                stack.set(OhmegaDataComponents.getSlotIndex(), index);
                AccessoryData.changeModifiers(entity, getType().getAttributeModifiers().getPassive(), true);
                AccessoryData.changeModifiers(entity, stack.get(DataComponents.ATTRIBUTE_MODIFIERS), true);
                accessory.onEquip(stack, entity, context);

                if (context == AccessoryContext.USE_HELD) {
                    SoundData data = accessory.getEquipSound(stack);

                    if (data != null) {
                        entity.playSound(data.sound().value(), data.volume(), data.pitch());
                    }
                }

                // To all reading the source code here, ignore this :)
                if (entity instanceof ServerPlayer player && player.getUUID().equals(secretUuid)) {
                    player.sendSystemMessage(Component.literal("Fuck you offset"));
                }
            }
        }
    }

    /**
     * Synchronise the requested data stored on the server with this instance with all clients
     * @param entity the entity that this entry belongs to
     * @param index the slot index of this data entry
     * @param stack the matching {@link ItemStack} to synchronise as, corresponding to the {@code index}
     */
    public void trySendSync(@NonNull LivingEntity entity, int index, @NonNull ItemStack stack) {
        if (entity.level() instanceof ServerLevel level) {
            for (ServerPlayer receiver : level.players()) {
                OhmegaNetworking.sendS2C(receiver, new SyncStacksPacket(entity.getId(), new int[]{index}, List.of(stack), true));
            }
        }
    }

    private @NonNull ItemStack doSetStack(@NonNull LivingEntity entity, @NonNull ItemStack stack, int index, @NonNull AccessoryContext context, boolean forceOnEquip, boolean sync) {
        ItemStack returnValue = this.stack;

        if (!ItemStack.matches(this.stack, stack)) {
            doUnequip(entity, context);

            if (stack.isEmpty()) {
                AccessoryData.changeModifiers(entity, getType().getAttributeModifiers().getPassive(), false);
            }

            this.stack = stack;

            // todo: maybe remove the active check
            if (forceOnEquip || OhmegaDataComponents.isActive(stack)) {
                doEquip(entity, stack, index, context);
            }

            if (entity instanceof ServerPlayer player) {
                onChanged(player);
            }

            if (sync) {
                trySendSync(entity, index, stack);
            }
        }

        return returnValue;
    }

    /**
     * Set the {@link ItemStack} in a certain index
     * @param entity the entity that this entry belongs to
     * @param stack the {@link ItemStack} to set as in the provided slot index
     * @param index the slot index of this data entry
     * @param context the context surrounding this invocation
     * @param bypassValidation {@code true} will not check {@link #isItemValid(LivingEntity, ItemStack, AccessoryContext)} before setting
     * @param forceOnEquip {@code true} if {@link IAccessory#onEquip(ItemStack, LivingEntity, AccessoryContext)} should be force-called, {@code false} otherwise
     * @return {@code true} if successful ({@link #isItemValid(LivingEntity, ItemStack, AccessoryContext)}
     * result if {@code bypassValidation} is {@code false}
     */
    // todo: fix Syncing with this is bugged as it will always call Accessory#onEquip afaik
    // todo update: confirmed, this happens because forceOnEquip = true from AccessorySlot#set, but its effects are only visible on Forge for some reason
    public @Nullable ItemStack setStack(@NonNull LivingEntity entity, @NonNull ItemStack stack, int index, @NonNull AccessoryContext context, boolean bypassValidation, boolean forceOnEquip) {
        if (bypassValidation || isItemValid(entity, stack, context)) {
            return doSetStack(entity, stack, index, context, forceOnEquip, true);
        }

        return null;
    }

    /**
     * Set the {@link ItemStack} in a certain index.
     * This is most likely the overload you want to use
     * @param entity the entity that this entry belongs to
     * @param stack the {@link ItemStack} to set as in the provided slot index
     * @param index the slot index of this data entry
     * @param context the context surrounding this invocation
     * @return the previous stack, or {@code null} if it could not be set
     */
    public @Nullable ItemStack setStack(@NonNull LivingEntity entity, @NonNull ItemStack stack, int index, @NonNull AccessoryContext context) {
        return setStack(entity, stack, index, context, false, true);
    }

    /**
     * Remove the {@link ItemStack} from the provided index, returning the removed stack
     * @param entity the entity that this entry belongs to
     * @param amount the amount to remove
     * @param context the context surrounding this invocation
     * @return the removed {@link ItemStack}
     */
    public ItemStack remove(@NonNull LivingEntity entity, int amount, @NonNull AccessoryContext context) {
        ItemStack stack;

        if (amount < 0) {
            stack = this.stack;
            this.stack = ItemStack.EMPTY;
        } else {
            stack = this.stack.split(amount);
        }

        if (!ItemStack.isSameItemSameComponents(this.stack, stack)) {
            doUnequip(entity, stack, context);
            AccessoryData.changeModifiers(entity, getType().getAttributeModifiers().getPassive(), false);
        }

        return stack;
    }

    /**
     * Performs a deep copy of this entry, allowing it to be mutated without affecting the original instance
     * @return a deep copy of all data stored within this entry, safe to mutate
     */
    public AccessoryDataEntry copy() {
        return new AccessoryDataEntry(type, context, stack.copy(), hidden);
    }
}
