package net.novatores.ohmega.api.common.menu;

import it.unimi.dsi.fastutil.ints.IntIntBiConsumer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.novatores.ohmega.api.client.screen.AccessoryScreens;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Optional;

/**
 * Base accessory slot, extend to add your own custom slot behaviour for your accessory extension(s).
 * By default, this class provides all the functionality required for the slot to function properly and as intended
 * @apiNote Although this class resides within the {@code common} directory, custom slots will only be provided on the client,
 * and this class will be used as the default implementation for the server, hence it not being {@code abstract}.
 * This should not cause issues as custom slots should only be modifying client-specific behaviour.
 * To enforce this, many methods have been marked with the {@code final} qualifier.
 * When modifying these safe methods, you can safely avoid using a logical side guard as custom slot types are guaranteed to only exist on the client
 */
public class AccessorySlot extends Slot implements IAccessorySlotProvider {
    private static final Container EMPTY_CONTAINER = new SimpleContainer(0);

    protected final @NonNull Player player;
    protected final @NonNull AccessoryData handler;
    private final int originalX;
    private final int originalY;
    private @Nullable WeakReference<@NonNull Slot> slotWrapperReference = null;
    private final @NonNull ArrayList<@NonNull IntIntBiConsumer> offsetListeners = new ArrayList<>();

    private boolean active = true;

    @ApiStatus.Internal
    public AccessorySlot(@NonNull Player player, int index, int x, int y) {
        super(EMPTY_CONTAINER, index, x, y);

        this.player = player;
        this.handler = OhmegaDataAttachments.getData(player);
        this.originalX = x;
        this.originalY = y;
    }

    @Override
    public boolean isActive() {
        if (active) {
            if (player.containerMenu instanceof IAccessoryMenu accessoryMenu) {
                if (!accessoryMenu.isAccessoryExtensionVisible()) {
                    return false;
                }
            }

            if (player.level().isClientSide()) {
                return AccessoryScreens.areExtensionWidgetsVisible();
            }

            return super.isActive();
        }

        return false;
    }

    @Override
    public final boolean mayPlace(@NonNull ItemStack stack) {
        if (!stack.isEmpty()) {
            Item item = stack.getItem();
            Accessory accessory = Accessories.get(item);

            if (accessory != null) {
                return handler.getEntry(getContainerSlot()).isItemValid(player, stack, AccessoryContext.SLOT);
            }
        }

        return false;
    }

    @Override
    public final boolean mayPickup(@NonNull Player player) {
        ItemStack stack = getItem();

        if (!stack.isEmpty()) {
            if (!EnchantmentHelper.has(stack, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE)) {
                Accessory accessory = Accessories.get(stack.getItem());

                if (accessory != null) {
                    return accessory.canUnequip(getItem(), player, AccessoryContext.SLOT);
                }

                return super.mayPickup(player);
            } else {
                return false;
            }
        }

        return true;
    }

    @Override
    public final @NonNull ItemStack getItem() {
        return handler.getEntry(getContainerSlot()).getStack();
    }

    @Override
    public final void onQuickCraft(@NonNull ItemStack oldStack, @NonNull ItemStack newStack) {}

    @Override
    public final int getMaxStackSize() {
        return 1;
    }

    @Override
    public final int getMaxStackSize(@NonNull ItemStack stack) {
        return getMaxStackSize();
    }

    @Override
    public final @NonNull ItemStack remove(int amount) {
        return handler.getEntry(getContainerSlot()).remove(player, amount, AccessoryContext.SLOT);
    }

    @Override
    public final void set(@NonNull ItemStack stack) {
        handler.getEntry(getContainerSlot()).setStack(player, stack, getContainerSlot(), AccessoryContext.SLOT);
    }

    @Override
    public final void setChanged() {}

    @Override
    public final boolean allowModification(@NonNull Player player) {
        return true;
    }

    @Override
    public Identifier getNoItemIcon() {
        return getType().getEmptySlotLocation();
    }

    @Override
    protected final void onQuickCraft(@NonNull ItemStack stack, int amount) {
        super.onQuickCraft(stack, amount);
    }

    @Override
    protected final void onSwapCraft(int amount) {
        super.onSwapCraft(amount);
    }

    @Override
    protected final void checkTakeAchievements(@NonNull ItemStack stack) {
        super.checkTakeAchievements(stack);
    }

    @Override
    public final void onTake(@NonNull Player player, @NonNull ItemStack stack) {
        super.onTake(player, stack);
    }

    @Override
    public final boolean hasItem() {
        return super.hasItem();
    }

    @Override
    public final void setByPlayer(@NonNull ItemStack stack) {
        super.setByPlayer(stack);
    }

    @Override
    public final void setByPlayer(@NonNull ItemStack stack, @NonNull ItemStack previous) {
        super.setByPlayer(stack, previous);
    }

    @Override
    public final @NonNull Optional<ItemStack> tryRemove(int amount, int max, @NonNull Player player) {
        return super.tryRemove(amount, max, player);
    }

    @Override
    public final @NonNull ItemStack safeTake(int amount, int max, @NonNull Player player) {
        return super.safeTake(amount, max, player);
    }

    @Override
    public final @NonNull ItemStack safeClone(@NonNull Player player) {
        return super.safeClone(player);
    }

    @Override
    public final @NonNull ItemStack safeInsert(@NonNull ItemStack stack) {
        return super.safeInsert(stack);
    }

    @Override
    public final @NonNull ItemStack safeInsert(@NonNull ItemStack stack, int amount) {
        return super.safeInsert(stack, amount);
    }

    @Override
    public final int getContainerSlot() {
        return super.getContainerSlot();
    }

    @Override
    public final boolean isFake() {
        return super.isFake();
    }

    @Override
    public @NonNull AccessorySlot get() {
        return this;
    }

    /**
     * Retrieve the accessory type that this slot is and will accept accessories for
     * @return this slot's {@link AccessoryType}
     */
    public final @NonNull AccessoryType getType() {
        return handler.getEntry(getContainerSlot()).getType();
    }

    /**
     * Adds a listener to invoking {@link #applyOffset(LazyPosition, int, int)}.
     * This is mostly useful for keeping widgets in line with an accessory slot
     * @param listener callback to add
     * @apiNote The x and y offsets are raw values, and are not relative to anything
     */
    public void addOffsetListener(IntIntBiConsumer listener) {
        offsetListeners.add(listener);
    }

    /**
     * Removes a listener to invoking {@link #applyOffset(LazyPosition, int, int)}
     * @param listener callback to remove
     * @return {@code true} if the specified listener was found
     */
    public boolean removeOffsetListener(IntIntBiConsumer listener) {
        return offsetListeners.remove(listener);
    }

    public void setActive(boolean value) {
        active = value;
    }

    @ApiStatus.Internal
    public final void applyOffset(LazyPosition extensionPosition, int xo, int yo) {
        int translatedXo = extensionPosition.x().get() + xo;
        int translatedYo = extensionPosition.y().get() + yo;

        if (slotWrapperReference != null) {
            Slot wrapperReference = slotWrapperReference.get();

            if (wrapperReference != null) {
                wrapperReference.x = originalX + translatedXo;
                wrapperReference.y = originalY + translatedYo;
            }
        }

        x = originalX + translatedXo;
        y = originalY + translatedYo;

        for (IntIntBiConsumer listener : offsetListeners) {
            listener.accept(xo, yo);
        }
    }

    @ApiStatus.Internal
    public final void setWrapperReference(@NonNull Slot slot) {
        slotWrapperReference = new WeakReference<>(slot);
    }

    @FunctionalInterface
    public interface Factory {
        @NonNull AccessorySlot construct(int index, int x, int y);
    }
}
