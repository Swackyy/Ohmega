package net.novatores.ohmega.api.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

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

    public static void extensionExtractPost(@NonNull GuiGraphicsExtractor gui, @NonNull AccessoryScreenExtension<?> extension) {
        IMPL.extensionExtractPost(gui, extension);
    }

    public static boolean extensionExtractPre(@NonNull GuiGraphicsExtractor gui, @NonNull AccessoryScreenExtension<?> extension) {
        return IMPL.extensionExtractPre(gui, extension);
    }

    public static void extensionInitPost(AccessoryScreenExtension<?> extension, AccessoryScreenExtension.WidgetAdder adder) {
        IMPL.extensionInitPost(extension, adder);
    }

    public static boolean extensionInitPre(AccessoryScreenExtension<?> extension, AccessoryScreenExtension.WidgetAdder adder) {
        return IMPL.extensionInitPre(extension, adder);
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
        void extensionExtractPost(@NonNull GuiGraphicsExtractor gui, @NonNull AccessoryScreenExtension<?> extension);

        boolean extensionExtractPre(@NonNull GuiGraphicsExtractor gui, @NonNull AccessoryScreenExtension<?> extension);

        void extensionInitPost(@NonNull AccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);

        boolean extensionInitPre(@NonNull AccessoryScreenExtension<?> extension, AccessoryScreenExtension.@NonNull WidgetAdder adder);

        boolean renderAccessoryLayer(@NonNull LivingEntityRenderState state, PoseStack stack);

        void renderAccessoryPost(@NonNull AccessoryRenderContext context);

        boolean renderAccessoryPre(@NonNull AccessoryRenderContext context);
    }
}
