package net.novatores.ohmega.common.command.node;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandKeyBuilder;
import net.novatores.ohmega.api.common.command.CommandUtils;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.dataattachment.AccessoryDataEntry;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ItemsCommand {
    public static final String ELEMENT_ROOT = "items";

    private static final String ARGUMENT_TARGET = "target";
    private static final String ARGUMENT_INCLUDE_AIR = "includeAir";

    public static final String ROOT_FEEDBACK = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).feedback();
    public static final String ROOT_FEEDBACK_EMPTY = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).feedback("empty");

    public static void define(CommandBuildContext context, LiteralArgumentBuilder<CommandSourceStack> builder) {
        builder
                .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                .executes(ItemsCommand::items)
                .then(Commands.argument(ARGUMENT_TARGET, EntityArgument.entity())
                        .executes(ItemsCommand::itemsWithTarget)
                        .then(Commands.argument(ARGUMENT_INCLUDE_AIR, BoolArgumentType.bool())
                                .executes(ItemsCommand::itemsWithEntityIncludeAir)));
    }

    private static int doItems(CommandContext<CommandSourceStack> context, Entity entity, boolean includeAir, boolean broadcast) throws CommandSyntaxException {
        LivingEntity target = CommandUtils.castLiving(entity);
        AccessoryData data = OhmegaDataAttachments.getData(target);
        List<Component> components = new ArrayList<>(data.size());
        CommandSourceStack source = context.getSource();

        for (AccessoryDataEntry entry : data.getEntries()) {
            ItemStack stack = entry.getStack();

            if (includeAir || !stack.isEmpty()) {
                components.add(Component.literal(stack.count() + " ").append(stack.getDisplayName()));
            }
        }

        if (components.isEmpty()) {
            source.sendSuccess(() -> Component.translatable(ROOT_FEEDBACK_EMPTY,
                    target.getDisplayName()
            ), broadcast);
            return Command.SINGLE_SUCCESS;
        }

        source.sendSuccess(() -> Component.translatable(ROOT_FEEDBACK,
                target.getDisplayName(),
                ComponentUtils.formatList(components, Component.literal(", "))
        ), broadcast);
        return Command.SINGLE_SUCCESS;
    }

    private static int items(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        return doItems(context, context.getSource().getEntity(), false, false);
    }

    private static int itemsWithTarget(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Entity target = EntityArgument.getEntity(context, ARGUMENT_TARGET);

        return doItems(context, target, false, !Objects.equals(context.getSource().getEntity(), target));
    }

    private static int itemsWithEntityIncludeAir(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Entity target = EntityArgument.getEntity(context, ARGUMENT_TARGET);
        boolean includeAir = BoolArgumentType.getBool(context, ARGUMENT_INCLUDE_AIR);

        return doItems(context, target, includeAir, !Objects.equals(context.getSource().getEntity(), target));
    }
}
