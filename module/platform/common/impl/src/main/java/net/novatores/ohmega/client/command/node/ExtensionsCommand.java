package net.novatores.ohmega.client.command.node;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.client.ui.AccessoryExtensions;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandKeyBuilder;
import net.novatores.ohmega.api.common.command.CommonCommandHelper;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class ExtensionsCommand {
    public static final String ELEMENT_ROOT = "extensions";

    public static final String ROOT_FEEDBACK = CommandKeyBuilder.clientCommand(Ohmega.MODID, ELEMENT_ROOT).feedback();

    public static <T extends SharedSuggestionProvider> void define(
            CommandBuildContext context, LiteralArgumentBuilder<T> builder, CommonCommandHelper<T> helper) {
        builder.executes(helper.executor(ExtensionsCommand::extensions));
    }

    private static int extensions(ICommonCommandSource source) {
        List<Component> components = new ArrayList<>();
        Set<Identifier> extensions = AccessoryExtensions.getExtensionKeys();

        for (Identifier id : extensions) {
            components.add(Component.literal(id.toString()).withStyle(ChatFormatting.GREEN));
        }

        source.sendSuccess(() -> Component.translatable(ROOT_FEEDBACK,
                extensions.size(),
                Component.literal("[").append(ComponentUtils.formatList(components, Component.literal(", "))).append("]")));
        return Command.SINGLE_SUCCESS;
    }
}
