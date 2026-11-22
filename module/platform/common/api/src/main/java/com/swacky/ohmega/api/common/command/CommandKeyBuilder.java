package com.swacky.ohmega.api.common.command;

import com.swacky.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Easily usable key builder for commands
 */
public final class CommandKeyBuilder {
    private final @NonNull List<String> components = new ArrayList<>();

    /**
     * Internally constructs a new {@link CommandKeyBuilder}
     *
     * @return the newly constructed builder
     */
    private static @NonNull CommandKeyBuilder of(String namespace) {
        return new CommandKeyBuilder().addAll(
                "command",
                Ohmega.MODID,
                namespace);
    }

    /**
     * Creates a key for a general top-level contextual hint with the provided string specifier as the key suffix
     *
     * @param suffix a final suffix to end the key with
     * @return the full string key for the context
     */
    public static @NonNull String context(@NonNull String namespace, @NonNull String suffix) {
        return of(namespace).add("context").add(suffix).toString();
    }

    /**
     * Creates a key for a general top-level exception with the provided string specifier as the key suffix
     *
     * @param suffix a final suffix to end the key with
     * @return the full string key for the exception
     */
    public static @NonNull String exception(@NonNull String namespace, @NonNull String suffix) {
        return of(namespace).add("exception").add(suffix).toString();
    }

    /**
     * Performs the same thing as {@link #exception(String, String)} but is for command arguments specifically
     *
     * @param suffix a final suffix to end the key with
     * @return the full string key for the exception
     */
    public static @NonNull String exceptionArgument(@NonNull String namespace, @NonNull String suffix) {
        return exception(namespace, "argument." + suffix);
    }

    /**
     * Creates a new builder for a command, given the command's string identifier
     * @param command a unique key for this command
     * @return a key builder for this command
     * @apiNote This should be used for both common and server only command nodes
     */
    public static @NonNull CommandKeyBuilder command(@NonNull String namespace, @NonNull String command) {
        return of(namespace).add(command);
    }

    /**
     * Creates a new builder for a client command, given the command's string identifier
     * @param command a unique key for this command
     * @return a key builder for this command
     * @apiNote This should be used for client only command nodes, common nodes should be fine using {@link #command(String, String)} instead
     */
    public static @NonNull CommandKeyBuilder clientCommand(@NonNull String namespace, @NonNull String command) {
        return command(namespace, command).add("client");
    }

    /**
     * Adds some general string to the output
     *
     * @param component string to add
     * @return this builder instance
     */
    public @NonNull CommandKeyBuilder add(@NonNull String component) {
        components.add(component);
        return this;
    }

    /**
     * Adds some general string to the output
     *
     * @param components string to add
     * @return this builder instance
     */
    public @NonNull CommandKeyBuilder addAll(@NonNull String... components) {
        this.components.addAll(List.of(components));
        return this;
    }

    /**
     * Finishes the builder with a feedback key given a suffix
     *
     * @param suffix a final suffix to end the key with
     * @return the final key for this feedback message
     */
    public @NonNull String feedback(@NonNull String suffix) {
        return add("feedback").add(suffix).toString();
    }

    /**
     * Finishes the builder with a feedback key
     *
     * @return the final key for this feedback message
     */
    public @NonNull String feedback() {
        return add("feedback").toString();
    }

    /**
     * Finishes the builder with an exception key given a suffix
     *
     * @param suffix a final suffix to end the key with
     * @return the final key for this exception message
     */
    public @NonNull String exception(@NonNull String suffix) {
        return add("exception").add(suffix).toString();
    }

    /**
     * Finishes the builder with an exception key
     *
     * @return the final key for this exception message
     */
    public @NonNull String exception() {
        return add("exception").toString();
    }

    /**
     * Converts the builder to a string by joining all key components with {@code .} characters
     *
     * @return the key represented by this builder
     */
    @Override
    public @NonNull String toString() {
        return String.join(".", components);
    }
}
