package net.novatores.ohmega.forge.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.forge.api.client.event.AccessoryLayerSubmitEvent;
import net.novatores.ohmega.forge.api.client.event.AccessoryRendererSubmitEvent;
import net.novatores.ohmega.api.client.event.OhmegaClientHooks;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionAreWidgetsVisibleEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionExtractEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionGetElementPositionEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionGetHeightEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionGetRectsEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionGetSnapLinesEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionGetWidthEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionHasClickedOutsideEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionInitEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionIsActiveEvent;
import net.novatores.ohmega.forge.api.client.event.ScreenExtensionSetVisibleEvent;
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
        return AccessoryLayerSubmitEvent.BUS.post(new AccessoryLayerSubmitEvent(state, stack));
    }

    @Override
    public void accessoryRendererSubmitPost(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        AccessoryRendererSubmitEvent.Post.BUS.post(new AccessoryRendererSubmitEvent.Post(renderer, context));
    }

    @Override
    public boolean accessoryRendererSubmitPre(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        return AccessoryRendererSubmitEvent.Pre.BUS.post(new AccessoryRendererSubmitEvent.Pre(renderer, context));
    }

    @Override
    public boolean screenExtensionAreWidgetsVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return ScreenExtensionAreWidgetsVisibleEvent.BUS.fire(new ScreenExtensionAreWidgetsVisibleEvent(extension, original)).returnValue;
    }

    @Override
    public void screenExtensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                           float partialTicks) {
        ScreenExtensionExtractEvent.Post.BUS.post(new ScreenExtensionExtractEvent.Post(extension, gui, mx, my, partialTicks));
    }

    @Override
    public boolean screenExtensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                             float partialTicks) {
        return ScreenExtensionExtractEvent.Pre.BUS.post(new ScreenExtensionExtractEvent.Pre(extension, gui, mx, my, partialTicks));
    }

    @Override
    public @NonNull LazyPosition screenExtensionGetElementPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original) {
        return ScreenExtensionGetElementPositionEvent.BUS.fire(new ScreenExtensionGetElementPositionEvent(extension, original)).position();
    }

    @Override
    public int screenExtensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return ScreenExtensionGetHeightEvent.BUS.fire(new ScreenExtensionGetHeightEvent(extension, original)).returnValue;
    }

    @Override
    public @NonNull ArrayList<@NonNull Rect2i> screenExtensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                       @NonNull ArrayList<@NonNull Rect2i> original) {
        return ScreenExtensionGetRectsEvent.BUS.fire(new ScreenExtensionGetRectsEvent(extension, original)).rects();
    }

    @Override
    public @NonNull ArrayList<@NonNull SnapLine> screenExtensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                             @NonNull ArrayList<@NonNull SnapLine> original) {
        return ScreenExtensionGetSnapLinesEvent.BUS.fire(new ScreenExtensionGetSnapLinesEvent(extension, original)).snapLines();
    }

    @Override
    public int screenExtensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return ScreenExtensionGetWidthEvent.BUS.fire(new ScreenExtensionGetWidthEvent(extension, original)).returnValue;
    }

    @Override
    public boolean screenExtensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        return ScreenExtensionHasClickedOutsideEvent.BUS.fire(new ScreenExtensionHasClickedOutsideEvent(extension, mx, my, original)).returnValue;
    }

    @Override
    public void screenExtensionInitPost(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        ScreenExtensionInitEvent.Post.BUS.post(new ScreenExtensionInitEvent.Post(extension, adder));
    }

    @Override
    public boolean screenExtensionInitPre(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        return ScreenExtensionInitEvent.Pre.BUS.post(new ScreenExtensionInitEvent.Pre(extension, adder));
    }

    @Override
    public boolean screenExtensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return ScreenExtensionIsActiveEvent.BUS.fire(new ScreenExtensionIsActiveEvent(extension, original)).returnValue;
    }

    @Override
    public boolean screenExtensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return ScreenExtensionSetVisibleEvent.BUS.fire(new ScreenExtensionSetVisibleEvent(extension, original)).returnValue;
    }
}
