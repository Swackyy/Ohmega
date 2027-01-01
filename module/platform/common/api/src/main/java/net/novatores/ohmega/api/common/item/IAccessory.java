package net.novatores.ohmega.api.common.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.novatores.ohmega.api.client.util.OhmegaClientUtil;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * The base interface for all accessory items.
 * <a href="https://github.com/Swackyy/Ohmega/wiki">Refer to the wiki</a>, or the example Angel Ring item for examples
 * <p>
 * To make an item an accessory, either:
 * <ul>
 *     <li>Make your {@link Item} class inherit this interface (recommended for your own items)</li>
 *     <li>Bind an {@link IAccessory} instance with {@link Accessories#bind(Item, IAccessory)} (intended for vanilla and other mods' items)</li>
 * </ul>
 * @apiNote One technical feature to be aware of is that internally, accessory instances are not stored with this class.
 * They are instead stored as the decorator {@link Accessory} class -- try not to store instances of {@link IAccessory},
 * but the wrapper instead to help with performance
 */
public interface IAccessory {
    /**
     * Called every tick when equipped in an accessory slot if {@link #shouldPreferInventoryTick(ItemStack)} returns {@code false}
     * Specifically, it is called at the end of {@link LivingEntity#tick()}
     * @param stack the {@link ItemStack} of this worn accessory
     * @param entity the {@link LivingEntity} wearing this accessory
     */
    default void accessoryTick(@NonNull ItemStack stack, @NonNull LivingEntity entity) {}

    /**
     * Allows for making accessories which act like leather boots, preventing sinking in powdered snow
     * @param stack the {@link ItemStack} of this worn accessory
     * @return {@code true} if walking on powdered snow should be allowed, {@code false} otherwise
     */
    default boolean allowWalkOnPowderSnow(@NonNull ItemStack stack) {
        return false;
    }

    /**
     * Allows you to choose on which 'n' ticks that the server state of accessories of this type will be updated to clients,
     * <strong>this never includes the zeroth tick, and returning {@code 0} will never sync at all</strong>
     * @param stack the {@link ItemStack} of this worn accessory
     * @return the modulo operand to use checking for which 'n' ticks the {@link ItemStack} should be updated
     * @apiNote This will only have an effect if {@link #shouldAutoSync(ItemStack)} returns {@code true}.
     * Higher values may have more noticeable lag on clients, but will incur less network overhead.
     * This has a {@code byte} return type as to discourage using particularly large numbers, as they shouldn't have any use in the first place
     */
    default byte autoSyncTickInterval(@NonNull ItemStack stack) {
        return 5;
    }

    /**
     * Dictates if the entity can wear the accessory
     * @param stack the {@link ItemStack} of this accessory item being (possibly) equipped
     * @param entity the {@link LivingEntity} attempting to equip this accessory
     * @param context information surrounding how the accessory may be equipped
     * @return {@code true} if it should be allowed to be worn, {@code false} otherwise
     */
    default boolean canEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return true;
    }

    /**
     * Dictates if the entity can take off the accessory
     * @param stack the {@link ItemStack} of this accessory item being (possibly) un-equipped
     * @param entity the {@link LivingEntity} attempting to un-equip this accessory
     * @param context information surrounding how the accessory may be un-equipped
     * @return {@code true} if it should be allowed to be unworn, {@code false} otherwise
     */
    default boolean canUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        return true;
    }

    /**
     * Determines if accessories can be worn when others are.
     * Called against every other currently accessory in the accessory inventory.
     * By default, Ohmega prevents entities from equipping two of the same accessory at once
     * @param stack the {@link ItemStack} of this accessory to test with
     * @param other the {@link ItemStack} of another accessory to test against
     * @return {@code true} if compatible, {@code false} otherwise
     */
    default boolean compatibleWith(@NonNull ItemStack stack, @NonNull ItemStack other) {
        if (!other.isEmpty()) {
            Accessory accessory = Accessories.get(other.getItem());

            if (accessory != null) {
                return accessory.unwrap() != this;
            }
        }

        return true;
    }

    /**
     * The sound to be played if the accessory is equipped through right-clicking this accessory binding as the held item
     * <p>
     * This is a replacement for the vanilla method to ensure easier compatibility and to add volume and pitch control
     * @param stack the {@link ItemStack} of this to be worn accessory
     * @return sound to be played, if present, or {@code null} to not play any sound
     */
    @Nullable
    default SoundData getEquipSound(@NonNull ItemStack stack) {
        return null;
    }

    /**
     * Will allow for changing mob visibility of entities wearing this accessory.
     * @param stack the {@link ItemStack} of this worn accessory
     * @param targetingEntity the entity that is targeting the wearer
     * @return the multiplier to submit, a value of {@code 1} will mean no change, and {@code 0} will prevent visibility at all
     */
    default double getMobVisibilityMultiplier(@NonNull ItemStack stack, @Nullable Entity targetingEntity) {
        return 1;
    }

    /**
     * Allows an accessory to act as a gold armour piece, preventing piglins from targeting the wearer
     * @param stack the {@link ItemStack} of this worn accessory
     * @return {@code true} to prevent piglin targeting, {@code false} otherwise
     */
    default boolean isPiglinSafe(@NonNull ItemStack stack) {
        return false;
    }

    /**
     * Called upon the entity equipping the accessory
     * @param stack the {@link ItemStack} of this accessory item being equipped
     * @param entity the {@link LivingEntity} equipping this accessory
     * @param context information surrounding how the accessory was equipped
     */
    default void onEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {}

    /**
     * Called when this accessory is worn and its corresponding slot's key-bind is first pressed
     * @param stack the {@link ItemStack} instance of this accessory in the slot corresponding to the pressed key-bind
     * @param player the {@link Player} wearing this accessory
     * @return {@code true} if a packet should be sent to the server requesting this method to be invoked, {@code false} otherwise.
     * Useful for conserving network usage if it is guaranteed nothing will occur on either side.
     * Implementing custom behaviour for this method will likely mean you will have to return {@code true}
     * @apiNote This will only work for accessories of key-bound types, configurable in the server config
     * <p>
     * It is recommended that when this is overridden and used, that a tooltip will be provided,
     * a component for the tooltip can be acquired from {@link OhmegaClientUtil#getBindTooltip(ItemStack)}.
     */
    default boolean onKeybindPress(@NonNull ItemStack stack, @NonNull Player player) {
        return false;
    }

    /**
     * Called when this accessory is worn and its corresponding slot's key-bind is released
     * @param stack the {@link ItemStack} instance of this accessory in the slot corresponding to the released key-bind
     * @param player the {@link Player} wearing this accessory
     * @return {@code true} if a packet should be sent to the server requesting this method to be invoked, {@code false} otherwise.
     * Useful for conserving network usage if it is guaranteed nothing will occur on either side.
     * Implementing custom behaviour for this method will likely mean you will have to return {@code true}
     * @apiNote This will only work for accessories of key-bound types, configurable in the server config
     */
    default boolean onKeybindRelease(@NonNull ItemStack stack, @NonNull Player player) {
        return false;
    }

    /**
     * Called upon the entity un-equipping the accessory
     * @param stack the {@link ItemStack} of this accessory item being un-equipped
     * @param entity the {@link LivingEntity} un-equipping this accessory
     * @param context information surrounding how the accessory was un-equipped
     */
    default void onUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {}


    /**
     * Dictates whether Ohmega should synchronise the server's {@link ItemStack} instance with each client every tick.
     * Could be useful for stack data component changes, which are not automatically discovered.
     * @param stack the {@link ItemStack} of this worn accessory
     * @return {@code true} if the server should send updates to clients every tick, {@code false} otherwise
     * @apiNote If possible, let Ohmega do the syncing internally instead of using this, which adds additional network overhead
     */
    default boolean shouldAutoSync(@NonNull ItemStack stack) {
        return false;
    }

    /**
     * Determines whether this item should be dropped when the {@link LivingEntity} wearing it dies.
     * This does not take priority over the keep inventory config behaviour returning {@code true} from any path
     * @param stack the {@link ItemStack} of this worn accessory
     * @param entity the {@link LivingEntity} wearing this accessory
     * @return {@code true} if this item should drop on death, {@code false} otherwise
     */
    default boolean shouldDropOnDeath(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        return !EnchantmentHelper.has(stack, EnchantmentEffectComponents.PREVENT_EQUIPMENT_DROP);
    }

    /**
     * Check whether {@link Item#inventoryTick(ItemStack, ServerLevel, Entity, EquipmentSlot)} should be called
     * <strong>instead of</strong> {@link #accessoryTick(ItemStack, LivingEntity)} when equipped in an accessory slot
     * @param stack the {@link ItemStack} of this worn accessory
     * @return
     * <ul>
     *     <li>{@code true}: only call {@link Item#inventoryTick(ItemStack, ServerLevel, Entity, EquipmentSlot)} every tick when equipped</li>
     *     <li>{@code false}: only call {@link #accessoryTick(ItemStack, LivingEntity)} every tick when equipped</li>
     * </ul>
     * @apiNote Take note that {@link Item#inventoryTick(ItemStack, ServerLevel, Entity, EquipmentSlot)} is only called on the server side
     */
    default boolean shouldPreferInventoryTick(@NonNull ItemStack stack) {
        return false;
    }

    /**
     * Determines if the vanilla {@link Item#use(Level, Player, InteractionHand)} will be preferred over Ohmega's built-in
     * right-click to equip behaviour ({@link AccessoryData#tryEquipOrSwap(LivingEntity, ItemStack)})
     * @param stack the {@link ItemStack} of this accessory item which is right-clicked
     * @return
     * <ul>
     *     <li>
     *         {@code true}: {@link Item#use(Level, Player, InteractionHand)} will run before,
     *         and if it returns a consuming {@link InteractionResult}, then the accessory will not be right-click-equipped
     *     </li>
     *     <li>
     *         {@code false}: Ohmega's right-click to equip behaviour will run first, and will only call {@link Item#use(Level, Player, InteractionHand)}
     *         if {@link AccessoryData#tryEquipOrSwap(LivingEntity, ItemStack)} returns a non-consuming {@link InteractionResult}
     *     </li>
     * </ul>
     */
    default boolean shouldPreferVanillaUse(@NonNull ItemStack stack) {
        return true;
    }
}
