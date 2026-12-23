
package net.novatores.ohmega.common.command.node;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandKeyBuilder;
import net.novatores.ohmega.api.common.command.CommandUtils;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.common.command.node.base.AbstractItemCommand;
import org.apache.commons.lang3.tuple.Pair;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

public final class ItemCommand extends AbstractItemCommand {
    private static final String ARGUMENT_TARGET = "target";
    private static final String ARGUMENT_INDEX = "index";
    private static final String ARGUMENT_TARGETS = "targets";
    private static final String ARGUMENT_COUNT = "count";

    public static final String ARGUMENT_INDEX_EXCEPTION = CommandKeyBuilder.command(Ohmega.MODID, ARGUMENT_INDEX).exception();

    public static final String GET_FEEDBACK = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).add(ELEMENT_GET).feedback();
    public static final String SET_FEEDBACK_MULTIPLE = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).add(ELEMENT_SET).feedback("multiple");
    public static final String SET_FEEDBACK_SINGLE = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).add(ELEMENT_SET).feedback("single");

    @SuppressWarnings("unchecked")
    private static final DynamicCommandExceptionType INDEX_EXCEPTION = new DynamicCommandExceptionType(object -> {
        Pair<Integer, Integer> pair = (Pair<Integer, Integer>) object;

        return Component.translatable(
                ARGUMENT_INDEX_EXCEPTION,
                pair.getLeft(),
                pair.getRight());
    });

    public static void define(CommandBuildContext context, LiteralArgumentBuilder<CommandSourceStack> builder) {
        builder
                .then(Commands.literal(ELEMENT_GET)
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument(ARGUMENT_TARGET, EntityArgument.entity())
                                .then(Commands.argument(ARGUMENT_INDEX, IntegerArgumentType.integer(0))
                                        .executes(ItemCommand::doGet))))
                .then(Commands.literal(ELEMENT_SET)
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument(ARGUMENT_TARGETS, EntityArgument.entities())
                                .then(Commands.argument(ARGUMENT_INDEX, IntegerArgumentType.integer(0))
                                        .then(Commands.argument(ARGUMENT_ITEM, ItemArgument.item(context))
                                                .executes(ItemCommand::set)
                                                .then(Commands.argument(ARGUMENT_COUNT, IntegerArgumentType.integer(1))
                                                        .executes(ItemCommand::setWithCount))))))
                .then(Commands.literal(ELEMENT_TYPE)
                        .then(Commands.argument(ARGUMENT_ITEM, ItemArgument.item(context))
                                .executes(ItemCommand::type)));
    }

    private static int doGet(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Entity target = EntityArgument.getEntity(context, ARGUMENT_TARGET);
        int index = IntegerArgumentType.getInteger(context, ARGUMENT_INDEX);

        ItemStack stack;
        AccessoryData data = OhmegaDataAttachments.getData(CommandUtils.castLiving(target));

        if (index >= 0 && index < data.size()) {
            stack = data.getEntry(index).getStack();
        } else {
            throw INDEX_EXCEPTION.create(Pair.of(index, data.size()));
        }

        CommandSourceStack source = context.getSource();

        source.sendSuccess(() -> Component.translatable(GET_FEEDBACK,
                target.getDisplayName(),
                stack.toString(),
                index
        ), !Objects.equals(source.getEntity(), target));
        return Command.SINGLE_SUCCESS;
    }

    private static int doSet(CommandContext<CommandSourceStack> context, Collection<? extends Entity> entities, int index, Holder<Item> item, int count) throws CommandSyntaxException {
        List<LivingEntity> targets = CommandUtils.castLiving(entities);

        for (LivingEntity target : targets) {
            AccessoryData data = OhmegaDataAttachments.getData(target);

            if (index >= 0 && index < data.size()) {
                data.getEntry(index).setStack(target, new ItemStack(item, count), index, AccessoryContext.COMMAND, true, true);
            } else {
                throw INDEX_EXCEPTION.create(Pair.of(index, data.size()));
            }
        }

        int size = targets.size();
        CommandSourceStack source = context.getSource();
        Component itemDisplayName = item.value().getDefaultInstance().getDisplayName();

        if (size == 1) {
            source.sendSuccess(() -> Component.translatable(SET_FEEDBACK_SINGLE,
                    index,
                    targets.getFirst().getDisplayName(),
                    count,
                    itemDisplayName
            ), true);
        } else {
            source.sendSuccess(() -> Component.translatable(SET_FEEDBACK_MULTIPLE,
                    index,
                    size,
                    count,
                    itemDisplayName
            ), true);
        }

        return Command.SINGLE_SUCCESS;
    }

    private static int set(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Collection<? extends Entity> targets = EntityArgument.getEntities(context, ARGUMENT_TARGETS);
        int index = IntegerArgumentType.getInteger(context, ARGUMENT_INDEX);
        Holder<Item> item = ItemArgument.getItem(context, ARGUMENT_ITEM).item();

        return doSet(context, targets, index, item, 1);
    }

    private static int setWithCount(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Collection<? extends Entity> targets = EntityArgument.getEntities(context, ARGUMENT_TARGETS);
        int index = IntegerArgumentType.getInteger(context, ARGUMENT_INDEX);
        Holder<Item> item = ItemArgument.getItem(context, ARGUMENT_ITEM).item();
        int count = IntegerArgumentType.getInteger(context, ARGUMENT_COUNT);

        return doSet(context, targets, index, item, count);
    }

    private static int type(CommandContext<CommandSourceStack> context) {
        return type(context, context.getSource()::sendSuccess);
    }
}
