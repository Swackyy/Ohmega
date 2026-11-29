plugins {
    id("ohmega-platform-impl")
    alias(libs.plugins.common.fabricLoom)
}

loom {
    accessWidenerPath.set(accessWidenerFile(apiProject()))
}

dependencies {
    minecraft(libs.platform.fabric.minecraft)
    compileOnly(libs.platform.fabric)
}
