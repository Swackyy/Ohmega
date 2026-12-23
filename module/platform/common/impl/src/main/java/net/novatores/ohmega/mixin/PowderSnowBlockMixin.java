package net.novatores.ohmega.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.novatores.ohmega.api.common.dataattachment.AccessoryDataEntry;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PowderSnowBlock.class)
abstract class PowderSnowBlockMixin extends Block implements BucketPickup {
    private PowderSnowBlockMixin(Properties properties) {
        super(properties);
    }

    @ModifyReturnValue(
            method = "canEntityWalkOnPowderSnow",
            at = @At(
                    value = "RETURN",
                    ordinal = 1))
    private static boolean canEntityWalkOnPowderSnow(boolean original, @Local(argsOnly = true) Entity entity) {
        if (entity instanceof LivingEntity living) {
            for (AccessoryDataEntry entry : OhmegaDataAttachments.getData(living).getEntries()) {
                ItemStack stack = entry.getStack();

                if (!stack.isEmpty()) {
                    Accessory accessory = Accessories.get(stack.getItem());

                    if (accessory != null && accessory.allowWalkOnPowderSnow(stack)) {
                        return true;
                    }
                }
            }
        }

        return original;
    }
}
