package net.novatores.ohmega.fabric.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.fabric.api.client.event.AccessoryLayerSubmitEvent;
import net.novatores.ohmega.fabric.api.client.event.AccessoryRendererSubmitEvent;
import net.novatores.ohmega.api.client.event.OhmegaClientHooks;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionAreWidgetsVisibleEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionExtractEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionGetElementPositionEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionGetHeightEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionGetRectsEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionGetSnapLinesEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionGetWidthEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionHasClickedOutsideEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionInitEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionIsActiveEvent;
import net.novatores.ohmega.fabric.api.client.event.ScreenExtensionSetVisibleEvent;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

@SuppressWarnings("unused")
public final class OhmegaClientHooksImpl implements OhmegaClientHooks.Service {
    @Override
    public boolean accessoryLayerSubmit(@NonNull LivingEntityRenderState state, @NonNull PoseStack stack) {
        return AccessoryLayerSubmitEvent.EVENT.invoker().process(state, stack);
    }

    @Override
    public void accessoryRendererSubmitPost(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        AccessoryRendererSubmitEvent.Post.EVENT.invoker().process(renderer, context);
    }

    @Override
    public boolean accessoryRendererSubmitPre(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        return AccessoryRendererSubmitEvent.Pre.EVENT.invoker().process(renderer, context);
    }

    @Override
    public boolean screenExtensionAreWidgetsVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return ScreenExtensionAreWidgetsVisibleEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public void screenExtensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                           float partialTicks) {
        ScreenExtensionExtractEvent.Post.EVENT.invoker().process(extension, gui, mx, my, partialTicks);
    }

    @Override
    public boolean screenExtensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                             float partialTicks) {
        return ScreenExtensionExtractEvent.Pre.EVENT.invoker().process(extension, gui, mx, my, partialTicks);
    }

    @Override
    public @NonNull LazyPosition screenExtensionGetElementPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original) {
        ScreenExtensionGetElementPositionEvent.EVENT.invoker().process(extension, original);
        return original;
    }

    @Override
    public int screenExtensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return ScreenExtensionGetHeightEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public @NonNull ArrayList<@NonNull Rect2i> screenExtensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                       @NonNull ArrayList<@NonNull Rect2i> original) {
        ScreenExtensionGetRectsEvent.EVENT.invoker().process(extension, original);
        return original;
    }

    @Override
    public @NonNull ArrayList<@NonNull SnapLine> screenExtensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                             @NonNull ArrayList<@NonNull SnapLine> original) {
        ScreenExtensionGetSnapLinesEvent.EVENT.invoker().process(extension, original);
        return original;
    }

    @Override
    public int screenExtensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return ScreenExtensionGetWidthEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public boolean screenExtensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        return ScreenExtensionHasClickedOutsideEvent.EVENT.invoker().process(extension, mx, my, original);
    }

    @Override
    public void screenExtensionInitPost(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        ScreenExtensionInitEvent.Post.EVENT.invoker().process(extension, adder);
    }

    @Override
    public boolean screenExtensionInitPre(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        return ScreenExtensionInitEvent.Pre.EVENT.invoker().process(extension, adder);
    }

    @Override
    public boolean screenExtensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return ScreenExtensionIsActiveEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public boolean screenExtensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return ScreenExtensionSetVisibleEvent.EVENT.invoker().process(extension, original);
    }
}
