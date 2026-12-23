package net.novatores.ohmega.compat.util.mixinconfig;

import net.novatores.ohmega.api.common.util.OhmegaPlatform;
import org.jspecify.annotations.NonNull;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

// Default method bodies must be manually defined even though source may state otherwise
@SuppressWarnings("RedundantMethodOverride")
public class OhmegaMixinConfigPlugin implements IMixinConfigPlugin {
    private final @NonNull String requiredModId;

    public OhmegaMixinConfigPlugin(@NonNull String requiredModId) {
        this.requiredModId = requiredModId;
    }

    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return OhmegaPlatform.isModLoaded(requiredModId);
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return List.of();
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
