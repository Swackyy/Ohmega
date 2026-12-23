package net.novatores.ohmega.common.command.node.base;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandFailureReference;
import net.novatores.ohmega.api.common.command.CommandKeyBuilder;
import net.novatores.ohmega.api.common.command.CommandSuccessReference;
import net.novatores.ohmega.api.common.command.CommandUtils;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.dataattachment.AccessoryDataEntry;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;

public abstract class AbstractDebugCommand {
    public static final String ELEMENT_ROOT = "debug";
    public static final String ELEMENT_DATA = "data";

    protected static final String ARGUMENT_INDEX = "index";

    public static final String DATA_FEEDBACK = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).add(ELEMENT_DATA).feedback();
    public static final String DATA_FEEDBACK_INDEX = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).add(ELEMENT_DATA).feedback("index");

    protected static int doData(CommandSuccessReference successReference, CommandFailureReference failureReference, Entity entity, int index,
                                boolean broadcast) throws CommandSyntaxException {
        LivingEntity target = CommandUtils.castLiving(entity);
        AccessoryData data = OhmegaDataAttachments.getData(target);
        Component name = target.getDisplayName();

        if (index < 0) {
            AccessoryData.CODEC.encodeStart(NbtOps.INSTANCE, data).resultOrPartial().ifPresent(tag ->
                    successReference.sendSuccess(() -> Component.translatable(DATA_FEEDBACK,
                            name,
                            NbtUtils.toPrettyComponent(tag)
                    ), broadcast));
        } else {
            if (index < data.size()) {
                AccessoryDataEntry.CODEC.encodeStart(NbtOps.INSTANCE, data.getEntry(index)).resultOrPartial().ifPresent(tag ->
                        successReference.sendSuccess(() -> Component.translatable(DATA_FEEDBACK_INDEX,
                                name,
                                index,
                                NbtUtils.toPrettyComponent(tag)
                        ), broadcast));
            } else {
                failureReference.sendFailure(Component.translatable(CommandUtils.EXCEPTION_BOUNDS_SLOTS, ARGUMENT_INDEX, index, name));
            }
        }

        return Command.SINGLE_SUCCESS;
    }

    protected static int doData(ICommonCommandSource source, Entity entity, int index, boolean broadcast) throws CommandSyntaxException {
        return doData(source, source, entity, index, broadcast);
    }
}
