package net.novatores.ohmega.common.block.dispenser;

import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.AABB;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.dataattachment.AccessoryDataEntry;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import org.jspecify.annotations.NonNull;

import java.util.List;

public final class AccessoryDispenseItemBehaviour extends DefaultDispenseItemBehavior {
    private static final AccessoryDispenseItemBehaviour INSTANCE = new AccessoryDispenseItemBehaviour();

    private AccessoryDispenseItemBehaviour() {}

    public static AccessoryDispenseItemBehaviour getInstance() {
        return INSTANCE;
    }

    @Override
    protected @NonNull ItemStack execute(BlockSource source, @NonNull ItemStack stack) {
        List<LivingEntity> entities = source.level().getEntitiesOfClass(
                LivingEntity.class,
                new AABB(source.pos().relative(source.state().getValue(DispenserBlock.FACING))),
                entity -> entity.isAlive() && !entity.isSpectator());

        if (!entities.isEmpty()) {
            for (LivingEntity entity : entities) {
                AccessoryData data = OhmegaDataAttachments.getData(entity);
                int index = data.getFirstMatchingSlot(Accessories.getType(entity, stack.getItem()), ItemStack::isEmpty);

                if (index >= 0) {
                    AccessoryDataEntry entry = data.getEntry(index);

                    if (entry.isItemValid(entity, stack, AccessoryContext.DISPENSE)) {
                        entry.setStack(entity, stack.split(1), index, AccessoryContext.DISPENSE);
                        return stack;
                    }
                }
            }
        }

        return super.execute(source, stack);
    }
}
