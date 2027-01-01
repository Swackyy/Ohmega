package net.novatores.ohmega.mixin;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.common.advancement.duck.DisplayInfoExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Advancement.Builder.class)
abstract class Advancement$BuilderMixin {
    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    @Shadow
    private Optional<DisplayInfo> display;

    @Inject(
            method = "build",
            at = @At(
                    value = "HEAD"))
    private void init(Identifier id, CallbackInfoReturnable<AdvancementHolder> cir) {
        display.ifPresent(info -> ((DisplayInfoExtension) info).ohmega$setAdvancementId(id));
    }
}
