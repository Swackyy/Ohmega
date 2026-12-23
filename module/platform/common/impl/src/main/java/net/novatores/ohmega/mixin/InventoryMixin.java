package net.novatores.ohmega.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryDataEntry;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Predicate;

@Mixin(Inventory.class)
abstract class InventoryMixin {
    @Shadow
    @Final
    public Player player;

    @Inject(
            method = "clearContent",
            at = @At(
                    value = "RETURN"))
    private void clearContent(CallbackInfo ci) {
        if (OhmegaServerConfig.getData().injectVanillaClear().get()) {
            OhmegaDataAttachments.getData(player).clearMatchingItems(player, null, -1, AccessoryContext.UNKNOWN);
        }
    }

    @ModifyReturnValue(
            method = "clearOrCountMatchingItems",
            at = @At(
                    value = "RETURN"))
    private int clearOrCountMatchingItems(int original, @Local(argsOnly = true) Predicate<ItemStack> filter, @Local(argsOnly = true) int max) {
        if (OhmegaServerConfig.getData().injectVanillaClear().get()) {
            original += OhmegaDataAttachments.getData(player).clearMatchingItems(player, filter, max, AccessoryContext.UNKNOWN);
        }

        return original;
    }

    @ModifyReturnValue(
            method = "contains(Lnet/minecraft/world/item/ItemStack;)Z",
            at = @At(
                    value = "RETURN",
                    ordinal = 1))
    private boolean contains(boolean original, @Local(argsOnly = true) ItemStack searchStack) {
        for (AccessoryDataEntry entry : OhmegaDataAttachments.getData(player).getEntries()) {
            ItemStack stack = entry.getStack();

            if (!stack.isEmpty() && ItemStack.isSameItemSameComponents(stack, searchStack)) {
                return true;
            }
        }

        return original;
    }

    @ModifyReturnValue(
            method = "contains(Lnet/minecraft/tags/TagKey;)Z",
            at = @At(
                    value = "RETURN",
                    ordinal = 1))
    private boolean contains(boolean original, @Local(argsOnly = true) TagKey<Item> tag) {
        for (AccessoryDataEntry entry : OhmegaDataAttachments.getData(player).getEntries()) {
            ItemStack stack = entry.getStack();

            if (!stack.isEmpty() && stack.is(tag)) {
                return true;
            }
        }

        return original;
    }

    @ModifyReturnValue(
            method = "contains(Ljava/util/function/Predicate;)Z",
            at = @At(
                    value = "RETURN",
                    ordinal = 1))
    private boolean contains(boolean original, @Local(argsOnly = true) Predicate<ItemStack> filter) {
        for (AccessoryDataEntry entry : OhmegaDataAttachments.getData(player).getEntries()) {
            if (filter.test(entry.getStack())) {
                return true;
            }
        }

        return original;
    }
}
