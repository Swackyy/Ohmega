package net.novatores.ohmega.api.common.command;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * A helper class for commands involving translation keys and {@link Entity} instance conversion to {@link LivingEntity}
 */
public final class CommandUtils {
    public static final @NonNull String CONTEXT_HOVER = CommandKeyBuilder.context(Ohmega.MODID, "hover");
    public static final @NonNull String EXCEPTION_ARGUMENT_LIVING = CommandKeyBuilder.exceptionArgument(Ohmega.MODID, "living");
    public static final @NonNull String EXCEPTION_BOUNDS_ARGUMENT = CommandKeyBuilder.exceptionArgument(Ohmega.MODID, "bounds_argument");
    public static final @NonNull String EXCEPTION_BOUNDS_SLOTS = CommandKeyBuilder.exceptionArgument(Ohmega.MODID, "bounds_slots");

    public static final @NonNull SimpleCommandExceptionType EXCEPTION_NO_LIVING = new SimpleCommandExceptionType(
            Component.translatable(EXCEPTION_ARGUMENT_LIVING));

    private CommandUtils() {}

    /**
     * Casts a {@link Entity} to a {@link LivingEntity} if possible, and throws an exception otherwise
     * @param target conversion target
     * @return the {@code target} cast to a {@link LivingEntity} if possible
     * @throws CommandSyntaxException an {@link #EXCEPTION_NO_LIVING} will be thrown if the provided {@code target} is not a {@link LivingEntity}
     */
    public static @NonNull LivingEntity castLiving(@NonNull Entity target) throws CommandSyntaxException {
        if (target instanceof LivingEntity entity) {
            return entity;
        }

        throw EXCEPTION_NO_LIVING.create();
    }

    /**
     * Casts a list of entities to living entities if possible.
     * Does not throw, and will simply skip over adding invalid entries to the returned list instead
     * @param targets conversion targets
     * @return a list of all valid {@link Entity} targets cast to their {@link LivingEntity} versions
     */
    public static @NonNull List<LivingEntity> castLiving(@NonNull Collection<? extends Entity> targets) {
        List<LivingEntity> list = new ArrayList<>(targets.size());

        for (Entity target : targets) {
            if (target instanceof LivingEntity entity) {
                list.add(entity);
            }
        }

        return list;
    }
}
