package net.novatores.ohmega.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
abstract class ItemStackMixin {
    @WrapOperation(
            method = "use",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/Item;use(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"))
    private InteractionResult use(Item item, Level level, Player player, InteractionHand hand, Operation<InteractionResult> handle) {
        Accessory accessory = Accessories.get(item);

        if (accessory != null) {
            ItemStack stack = (ItemStack) (Object) this;

            if (accessory.shouldPreferVanillaUse(stack)) {
                InteractionResult candidate = handle.call(item, level, player, hand);

                if (candidate.consumesAction()) {
                    return candidate;
                }

                candidate = OhmegaDataAttachments.getData(player).tryEquipOrSwap(player, stack);

                if (candidate.consumesAction()) {
                    return candidate;
                }

                return InteractionResult.PASS;
            } else {
                InteractionResult candidate = OhmegaDataAttachments.getData(player).tryEquipOrSwap(player, stack);

                if (candidate.consumesAction()) {
                    return candidate;
                }

                candidate = handle.call(item, level, player, hand);

                if (candidate.consumesAction()) {
                    return candidate;
                }

                return InteractionResult.PASS;
            }
        }

        return handle.call(item, level, player, hand);
    }
}
