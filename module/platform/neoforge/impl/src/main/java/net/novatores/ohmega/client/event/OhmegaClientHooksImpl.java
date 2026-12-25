package net.novatores.ohmega.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.neoforged.neoforge.common.NeoForge;
import net.novatores.ohmega.api.client.event.AccessoryExtensionExtractEvent;
import net.novatores.ohmega.api.client.event.AccessoryExtensionInitEvent;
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
        return false;
    }

    @Override
    public void extensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui) {
        NeoForge.EVENT_BUS.post(new AccessoryExtensionExtractEvent.Post(extension, gui));
    }

    @Override
    public boolean extensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui) {
        return NeoForge.EVENT_BUS.post(new AccessoryExtensionExtractEvent.Pre(extension, gui)).isCanceled();
    }

    @Override
    public int extensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return 0;
    }

    @Override
    public @NonNull LazyPosition extensionGetPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original) {
        return null;
    }

    @Override
    public @NonNull ArrayList<@NonNull Rect2i> extensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull Rect2i> original) {
        return null;
    }

    @Override
    public @NonNull ArrayList<@NonNull SnapLine> extensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull ArrayList<@NonNull SnapLine> original) {
        return null;
    }

    @Override
    public int extensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return 0;
    }

    @Override
    public boolean extensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        return false;
    }

    @Override
    public void extensionInitPost(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        NeoForge.EVENT_BUS.post(new AccessoryExtensionInitEvent.Post(extension, adder));
    }

    @Override
    public boolean extensionInitPre(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder) {
        return NeoForge.EVENT_BUS.post(new AccessoryExtensionInitEvent.Pre(extension, adder)).isCanceled();
    }

    @Override
    public boolean extensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return false;
    }

    @Override
    public boolean extensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return false;
    }

    @Override
    public boolean renderAccessoryLayer(@NonNull LivingEntityRenderState state, PoseStack stack) {
        return NeoForge.EVENT_BUS.post(new AccessoryLayerRenderEvent(state, stack)).isCanceled();
    }

    @Override
    public void renderAccessoryPost(@NonNull AccessoryRenderContext context) {
        NeoForge.EVENT_BUS.post(new AccessoryRenderEvent.Post(context));
    }

    @Override
    public boolean renderAccessoryPre(@NonNull AccessoryRenderContext context) {
        return NeoForge.EVENT_BUS.post(new AccessoryRenderEvent.Pre(context)).isCanceled();
    }
}
