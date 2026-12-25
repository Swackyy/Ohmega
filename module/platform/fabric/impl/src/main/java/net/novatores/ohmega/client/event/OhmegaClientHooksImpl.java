package net.novatores.ohmega.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.api.client.event.AccessoryExtensionAreWidgetsVisibleEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionExtractEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionGetHeightEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionGetPositionEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionGetRectsEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionGetSnapLinesEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionGetWidthEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionHasClickedOutsideEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionInitEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionIsActiveEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionSetVisibleEvent;
import net.novatores.ohmega.api.client.event.AccessoryLayerRenderEvent;
import net.novatores.ohmega.api.client.event.AccessoryRenderEvent;
import net.novatores.ohmega.api.client.event.OhmegaClientHooks;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

@SuppressWarnings("unused")
public final class OhmegaClientHooksImpl implements OhmegaClientHooks.Service {
    @Override
    public boolean extensionAreWidgetsVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return AccessoryExtensionAreWidgetsVisibleEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public void extensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui) {
        AccessoryExtensionExtractEvent.Post.EVENT.invoker().process(extension, gui);
    }

    @Override
    public boolean extensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui) {
        return AccessoryExtensionExtractEvent.Pre.EVENT.invoker().process(extension, gui);
    }

    @Override
    public int extensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return AccessoryExtensionGetHeightEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public @NonNull LazyPosition extensionGetPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original) {
        AccessoryExtensionGetPositionEvent.EVENT.invoker().process(extension, original);
        return original;
    }

    @Override
    public @NonNull ArrayList<@NonNull Rect2i> extensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                 @NonNull ArrayList<@NonNull Rect2i> original) {
        AccessoryExtensionGetRectsEvent.EVENT.invoker().process(extension, original);
        return original;
    }

    @Override
    public @NonNull ArrayList<@NonNull SnapLine> extensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                       @NonNull ArrayList<@NonNull SnapLine> original) {
        AccessoryExtensionGetSnapLinesEvent.EVENT.invoker().process(extension, original);
        return original;
    }

    @Override
    public int extensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return AccessoryExtensionGetWidthEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public boolean extensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        return AccessoryExtensionHasClickedOutsideEvent.EVENT.invoker().process(extension, mx, my, original);
    }

    @Override
    public void extensionInitPost(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        AccessoryExtensionInitEvent.Post.EVENT.invoker().process(extension, adder);
    }

    @Override
    public boolean extensionInitPre(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        return AccessoryExtensionInitEvent.Pre.EVENT.invoker().process(extension, adder);
    }

    @Override
    public boolean extensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return AccessoryExtensionIsActiveEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public boolean extensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return AccessoryExtensionSetVisibleEvent.EVENT.invoker().process(extension, original);
    }

    @Override
    public boolean renderAccessoryLayer(@NonNull LivingEntityRenderState state, PoseStack stack) {
        return AccessoryLayerRenderEvent.EVENT.invoker().process(state, stack);
    }

    @Override
    public void renderAccessoryPost(@NonNull AccessoryRenderContext context) {
        AccessoryRenderEvent.Post.EVENT.invoker().process(context);
    }

    @Override
    public boolean renderAccessoryPre(@NonNull AccessoryRenderContext context) {
        return AccessoryRenderEvent.Pre.EVENT.invoker().process(context);
    }
}
