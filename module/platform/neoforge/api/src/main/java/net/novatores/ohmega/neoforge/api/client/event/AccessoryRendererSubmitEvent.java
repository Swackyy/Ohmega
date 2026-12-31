package net.novatores.ohmega.neoforge.api.client.event;

import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for every call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}
 */
public abstract sealed class AccessoryRendererSubmitEvent extends Event {
    public final @NonNull IAccessoryRenderer renderer;
    public final @NonNull AccessoryRenderContext context;

    public AccessoryRendererSubmitEvent(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        this.renderer = renderer;
        this.context = context;
    }

    /**
     * Invoked just after each call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}
     */
    public static final class Post extends AccessoryRendererSubmitEvent {
        public Post(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
            super(renderer, context);
        }
    }

    /**
     * Invoked just before each call to {@link IAccessoryRenderer#submit(AccessoryRenderContext)}, and allows cancelling
     */
    public static final class Pre extends AccessoryRendererSubmitEvent implements ICancellableEvent {
        public Pre(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
            super(renderer, context);
        }
    }
}
