package net.novatores.ohmega.api.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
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

    public static boolean extensionAreWidgetsVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return IMPL.extensionAreWidgetsVisible(extension, original);
    }

    public static void extensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui) {
        IMPL.extensionExtractPost(extension, gui);
    }

    public static boolean extensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui) {
        return IMPL.extensionExtractPre(extension, gui);
    }

    public static int extensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return IMPL.extensionGetHeight(extension, original);
    }

    public static @NonNull LazyPosition extensionGetPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original) {
        return IMPL.extensionGetPosition(extension, original);
    }

    public static @NonNull ArrayList<@NonNull Rect2i> extensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                        @NonNull ArrayList<@NonNull Rect2i> original) {
        return IMPL.extensionGetRects(extension, original);
    }

    public static @NonNull ArrayList<@NonNull SnapLine> extensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                              @NonNull ArrayList<@NonNull SnapLine> original) {
        return IMPL.extensionGetSnapLines(extension, original);
    }

    public static int extensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original) {
        return IMPL.extensionGetWidth(extension, original);
    }

    public static boolean extensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original) {
        return IMPL.extensionHasClickedOutside(extension, mx, my, original);
    }

    public static void extensionInitPost(WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.WidgetAdder adder) {
        IMPL.extensionInitPost(extension, adder);
    }

    public static boolean extensionInitPre(WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.WidgetAdder adder) {
        return IMPL.extensionInitPre(extension, adder);
    }

    public static boolean extensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return IMPL.extensionIsActive(extension, original);
    }

    public static boolean extensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original) {
        return IMPL.extensionSetVisible(extension, original);
    }

    public static boolean renderAccessoryLayer(LivingEntityRenderState state, PoseStack stack) {
        return IMPL.renderAccessoryLayer(state, stack);
    }

    public static void renderAccessoryPost(AccessoryRenderContext context) {
        IMPL.renderAccessoryPost(context);
    }

    public static boolean renderAccessoryPre(AccessoryRenderContext context) {
        return IMPL.renderAccessoryPre(context);
    }

    public interface Service {
        boolean extensionAreWidgetsVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);

        void extensionExtractPost(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui);

        boolean extensionExtractPre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui);

        int extensionGetHeight(@NonNull WrappedAccessoryScreenExtension<?> extension, int original);

        @NonNull LazyPosition extensionGetPosition(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull LazyPosition original);

        @NonNull ArrayList<@NonNull Rect2i> extensionGetRects(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                              @NonNull ArrayList<@NonNull Rect2i> original);

        @NonNull ArrayList<@NonNull SnapLine> extensionGetSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension,
                                                                    @NonNull ArrayList<@NonNull SnapLine> original);

        int extensionGetWidth(@NonNull WrappedAccessoryScreenExtension<?> extension, int original);

        boolean extensionHasClickedOutside(@NonNull WrappedAccessoryScreenExtension<?> extension, double mx, double my, boolean original);

        void extensionInitPost(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);

        boolean extensionInitPre(@NonNull WrappedAccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);

        boolean extensionIsActive(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);

        boolean extensionSetVisible(@NonNull WrappedAccessoryScreenExtension<?> extension, boolean original);

        boolean renderAccessoryLayer(@NonNull LivingEntityRenderState state, PoseStack stack);

        void renderAccessoryPost(@NonNull AccessoryRenderContext context);

        boolean renderAccessoryPre(@NonNull AccessoryRenderContext context);
    }
}
