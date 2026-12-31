package net.novatores.ohmega.forge.common.init;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import org.jspecify.annotations.NonNull;

public final class OhmegaDataAttachmentsImpl implements OhmegaDataAttachments.Service {
    public static final Capability<AccessoryData> ACCESSORIES = CapabilityManager.get(new CapabilityToken<>() {});

    @Override
    public @NonNull AccessoryData getData(@NonNull LivingEntity entity) {
        return entity.getCapability(ACCESSORIES).orElseThrow(() ->
                new NullPointerException("Accessory data fetched for entity '" + entity.getPlainTextName() + "' is not present"));
    }

    @Override
    public void setData(@NonNull LivingEntity entity, @NonNull AccessoryData data) {
        getData(entity).copyFrom(data);
    }

    public static boolean isAccessoryDataPresent(LivingEntity entity) {
        return entity.getCapability(ACCESSORIES).isPresent();
    }
}
