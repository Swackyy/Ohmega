package net.novatores.ohmega.neoforge.common.init;

import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import org.jspecify.annotations.NonNull;

import java.util.function.Supplier;

public final class OhmegaDataAttachmentsImpl implements OhmegaDataAttachments.Service {
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Ohmega.MODID);

    public static final Supplier<AttachmentType<AccessoryData>> ACCESSORY = register("accessory_data", () ->
            AttachmentType.builder(AccessoryData::new)
                    .serialize(AccessoryData.MAP_CODEC)
                    .build());

    private static <T> Supplier<AttachmentType<T>> register(String id, Supplier<AttachmentType<T>> supplier) {
        return ATTACHMENT_TYPES.register(id, supplier);
    }

    public static void register(IEventBus bus) {
        ATTACHMENT_TYPES.register(bus);
    }

    @Override
    public @NonNull AccessoryData getData(@NonNull LivingEntity entity) {
        return entity.getData(ACCESSORY);
    }

    @Override
    public void setData(@NonNull LivingEntity entity, @NonNull AccessoryData data) {
        entity.setData(ACCESSORY, data);
    }
}
