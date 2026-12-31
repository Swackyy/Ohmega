package net.novatores.ohmega.forge.api.client.event;

import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for every call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}
 */
public sealed interface AccessoryRendererSubmitEvent {
    /**
     * Invoked just after each call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}
     * @param renderer current candidate for rendering
     * @param context bundled contextual wrapper instance that contains useful fields and helpers
     */
    record Post(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) implements AccessoryRendererSubmitEvent, RecordEvent {
        public static final @NonNull EventBus<@NonNull Post> BUS = EventBus.create(Post.class);

        @ApiStatus.Internal
        public Post {}
    }

    /**
     * Invoked just before each call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}, and allows cancelling
     * @param renderer current candidate for rendering
     * @param context bundled contextual wrapper instance that contains useful fields and helpers
     */
    record Pre(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) implements AccessoryRendererSubmitEvent, RecordEvent, Cancellable {
        public static final @NonNull CancellableEventBus<@NonNull Pre> BUS = CancellableEventBus.create(Pre.class);

        @ApiStatus.Internal
        public Pre {}
    }
}
