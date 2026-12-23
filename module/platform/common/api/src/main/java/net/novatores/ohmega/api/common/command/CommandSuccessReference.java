package net.novatores.ohmega.api.common.command;

import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

import java.util.function.Supplier;

/**
 * Utility to capture a reference to a command source's {@code sendSuccess}
 */
@FunctionalInterface
public interface CommandSuccessReference {
    void sendSuccess(@NonNull Supplier<@NonNull Component> messageSupplier, boolean broadcast);
}
