package com.swacky.ohmega.client.command;

import com.swacky.ohmega.api.client.command.OhmegaClientCommandNodes;
import com.swacky.ohmega.client.command.node.HelpClientCommand;
import org.jspecify.annotations.NonNull;

public final class OhmegaClientCommandNodesImpl implements OhmegaClientCommandNodes.Service {
    @Override
    public @NonNull String getHelpCommandFeedbackKey() {
        return HelpClientCommand.ROOT_FEEDBACK;
    }

    @Override
    public OhmegaClientCommandNodes.@NonNull HelpNodeConfigurer getHelpCommandNodeConfigurer() {
        return HelpClientCommand::define;
    }
}
