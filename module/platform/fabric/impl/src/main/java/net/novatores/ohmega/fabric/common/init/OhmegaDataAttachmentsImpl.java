package net.novatores.ohmega.fabric.common.init;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.world.entity.LivingEntity;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

public final class OhmegaDataAttachmentsImpl implements OhmegaDataAttachments.Service {
    public static final AttachmentType<AccessoryData> ACCESSORY = register("accessory_data", builder -> builder
            .initializer(AccessoryData::new)
            .persistent(AccessoryData.CODEC));

    private static <T> AttachmentType<T> register(String id, Consumer<AttachmentRegistry.Builder<T>> consumer) {
        return AttachmentRegistry.create(Ohmega.id(id), consumer);
    }

    public static void init() {}

    @Override
    public @NonNull AccessoryData getData(@NonNull LivingEntity entity) {
        return entity.getAttachedOrCreate(ACCESSORY);
    }

    @Override
    public void setData(@NonNull LivingEntity entity, @NonNull AccessoryData data) {
        entity.setAttached(ACCESSORY, data);
    }
}
