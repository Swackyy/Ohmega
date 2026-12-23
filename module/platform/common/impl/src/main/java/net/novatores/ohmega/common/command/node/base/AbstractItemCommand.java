package net.novatores.ohmega.common.command.node.base;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandKeyBuilder;
import net.novatores.ohmega.api.common.command.CommandSuccessReference;
import net.novatores.ohmega.api.common.item.Accessories;

public abstract class AbstractItemCommand {
    public static final String ELEMENT_ROOT = "item";
    public static final String ELEMENT_GET = "get";
    public static final String ELEMENT_SET = "set";
    public static final String ELEMENT_TYPE = "type";

    protected static final String ARGUMENT_ITEM = "item";

    public static final String TYPE_FEEDBACK = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).add(ELEMENT_TYPE).feedback();

    protected static int type(CommandContext<?> context, CommandSuccessReference successReference) {
        Item item = ItemArgument.getItem(context, ARGUMENT_ITEM).item().value();

        successReference.sendSuccess(() -> Component.translatable(TYPE_FEEDBACK,
                Component.literal(item.toString()).withStyle(ChatFormatting.GREEN),
                Component.literal(Accessories.getType(null, item).toString()).withStyle(ChatFormatting.GREEN)
        ), false);
        return Command.SINGLE_SUCCESS;
    }
}
