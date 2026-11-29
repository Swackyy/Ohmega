plugins {
    id("ohmega-module")
    alias(libs.plugins.common.fabricLoom)
}

// There are no Javadocs (or not supposed to be) in compat modules,
// so we don't need this causing random annoying issues
tasks.named ("javadoc") {
    enabled = false
}

val commonImplProject: Project = commonImplProject()

// Remove when project isolation viable
evaluationDependsOn(commonImplProject.path)

loom {
    accessWidenerPath.set(accessWidenerFile(commonImplProject().apiProject()))
}

repositories {
    maven {
        name = "Sponge"
        url = uri("https://repo.spongepowered.org/repository/maven-public")
    }
}

dependencies {
    apiModuleDependency(this, commonImplProject.apiProject())
    minecraft(libs.platform.fabric.minecraft)
    compileOnly(libs.platform.fabric)
}
