plugins {
    id("ohmega-platform")
    alias(libs.plugins.common.fabricLoom)
}

loom {
    accessWidenerPath.set(accessWidenerFile(project))
}

dependencies {
    minecraft(libs.platform.fabric.minecraft)
    // Uses 'implementation' so ClassTweaker still applies
    implementation(libs.platform.fabric.dependency.fabricApi)
}
