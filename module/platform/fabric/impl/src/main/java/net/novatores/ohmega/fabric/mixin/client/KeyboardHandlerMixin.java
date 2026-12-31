package net.novatores.ohmega.fabric.mixin.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import net.novatores.ohmega.client.event.ClientCallbacks;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
abstract class KeyboardHandlerMixin {
    @Shadow @Final private Minecraft minecraft;

    @Inject(
            method = "keyPress",
            at = @At(
                    value = "TAIL"))
    private void keyPress_consume(long window, int action, KeyEvent event, CallbackInfo ci) {
        if (window == minecraft.getWindow().handle()) {
            ClientCallbacks.onKeyInput(event, action);
        }
    }

    @Inject(
            method = "keyPress",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/KeyMapping;set(Lcom/mojang/blaze3d/platform/InputConstants$Key;Z)V",
                    shift = At.Shift.AFTER,
                    ordinal = 1))
    private void keyPress_release(long handle, int action, KeyEvent event, CallbackInfo ci) {
        if (action == InputConstants.RELEASE && minecraft.gui.screen() == null) {
            ClientCallbacks.onChangeAccessorySlotKeyMappingState(event, false);
        }
    }
}
