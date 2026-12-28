package net.novatores.ohmega.api.common.init;

import net.minecraft.world.entity.LivingEntity;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Holds Ohmega's registered data attachments (the name may vary by mod-loader)
 */
public final class OhmegaDataAttachments {
    private static final @NonNull Service IMPL = Ohmega.loadService(Service.class);

    private OhmegaDataAttachments() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    /**
     * Get the accessory data attached to a given entity
     * @param entity the entity to retrieve the data from
     * @return the attached {@link AccessoryData} instance on the given entity
     */
    public static AccessoryData getData(@NonNull LivingEntity entity) {
        return IMPL.getData(entity);
    }

    /**
     * Sets the accessory data on a given entity to a new instance
     * @param entity the entity to set the data on
     * @param data the new data to set with
     * @apiNote Due to some multi-loader shenanigans, this is not guaranteed to set the attached data to the exact provided instance object,
     * and instead it may just use {@link AccessoryData#copyFrom(AccessoryData)}
     */
    public static void setData(LivingEntity entity, AccessoryData data) {
        IMPL.setData(entity, data);
    }

    @LoaderService
    public interface Service {
        @NonNull AccessoryData getData(@NonNull LivingEntity entity);

        void setData(@NonNull LivingEntity entity, @NonNull AccessoryData data);
    }
}
