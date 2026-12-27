package net.novatores.ohmega.api.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Client event postings, mostly used internally, however you may find invoking them yourself useful in certain scenarios
 * @apiNote Currently the event postings are not documented, but this may change in the future.
 * The names should, however, be informative enough to use them
 */
public final class OhmegaClientHooks {
    private static final @NonNull Service IMPL = OhmegaClient.loadService(Service.class);

    private OhmegaClientHooks() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    public static boolean accessoryLayerSubmit(@NonNull LivingEntityRenderState state, @NonNull PoseStack stack) {
        return IMPL.accessoryLayerSubmit(state, stack);
    }

    public static void accessoryRendererSubmitPost(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        IMPL.accessoryRendererSubmitPost(renderer, context);
    }

    public static boolean accessoryRendererSubmitPre(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        return IMPL.accessoryRendererSubmitPre(renderer, context);
    }

    public static boolean screenExtensionAreWidgetsVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return IMPL.screenExtensionAreWidgetsVisible(extension, original);
    }

    public static void screenExtensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                                  float partialTicks) {
        IMPL.screenExtensionExtractPost(extension, gui, mx, my, partialTicks);
    }

    public static boolean screenExtensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx,
                                                    int my, float partialTicks) {
        return IMPL.screenExtensionExtractPre(extension, gui, mx, my, partialTicks);
    }

    public static @NonNull LazyPosition screenExtensionGetElementPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original) {
        return IMPL.screenExtensionGetElementPosition(extension, original);
    }

    public static int screenExtensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return IMPL.screenExtensionGetHeight(extension, original);
    }

    public static @NonNull ArrayList<@NonNull Rect2i> screenExtensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                              @NonNull ArrayList<@NonNull Rect2i> original) {
        return IMPL.screenExtensionGetRects(extension, original);
    }

    public static @NonNull ArrayList<@NonNull SnapLine> screenExtensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                                    @NonNull ArrayList<@NonNull SnapLine> original) {
        return IMPL.screenExtensionGetSnapLines(extension, original);
    }

    public static int screenExtensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return IMPL.screenExtensionGetWidth(extension, original);
    }

    public static boolean screenExtensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        return IMPL.screenExtensionHasClickedOutside(extension, mx, my, original);
    }

    public static void screenExtensionInitPost(WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.WidgetAdder adder) {
        IMPL.screenExtensionInitPost(extension, adder);
    }

    public static boolean screenExtensionInitPre(WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.WidgetAdder adder) {
        return IMPL.screenExtensionInitPre(extension, adder);
    }

    public static boolean screenExtensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return IMPL.screenExtensionIsActive(extension, original);
    }

    public static boolean screenExtensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return IMPL.screenExtensionSetVisible(extension, original);
    }

    public interface Service {
        boolean accessoryLayerSubmit(@NonNull LivingEntityRenderState state, @NonNull PoseStack stack);

        void accessoryRendererSubmitPost(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context);

        boolean accessoryRendererSubmitPre(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context);

        boolean screenExtensionAreWidgetsVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);

        void screenExtensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                        float partialTicks);

        boolean screenExtensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                          float partialTicks);

        @NonNull LazyPosition screenExtensionGetElementPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original);

        int screenExtensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original);

        @NonNull ArrayList<@NonNull Rect2i> screenExtensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                    @NonNull ArrayList<@NonNull Rect2i> original);

        @NonNull ArrayList<@NonNull SnapLine> screenExtensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                          @NonNull ArrayList<@NonNull SnapLine> original);

        int screenExtensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original);

        boolean screenExtensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original);

        void screenExtensionInitPost(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);

        boolean screenExtensionInitPre(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);

        boolean screenExtensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);

        boolean screenExtensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);
    }
}
