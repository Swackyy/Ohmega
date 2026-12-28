package net.novatores.ohmega.api.common.init;

import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.advancement.trigger.AccessoryChangeTrigger;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Holds Ohmega's registered criteria triggers
 */
public final class OhmegaCriteriaTriggers {
    private static final @NonNull Service IMPL = Ohmega.loadService(Service.class);

    private OhmegaCriteriaTriggers() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    /**
     * Retrieve the registered {@link AccessoryChangeTrigger} singleton
     * @return the registered accessory change trigger singleton instance
     */
    public static AccessoryChangeTrigger getAccessoryChange() {
        return IMPL.getAccessoryChange();
    }

    @LoaderService
    public interface Service {
        @NonNull String ACCESSORY_CHANGE_KEY = "accessory_change";

        @NonNull AccessoryChangeTrigger getAccessoryChange();
    }
}
