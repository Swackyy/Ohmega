plugins {
    id("ohmega-loader-api")
    alias(libs.plugins.common.fabricLoom)
}

repositories {
    maven {
        name = "Fuzss"
        url = uri("https://raw.githubusercontent.com/Fuzss/modresources/main/maven")
    }
}

loom {
    accessWidenerPath.set(accessWidenerFile(commonImplProject().apiProject()))
}

dependencies {
    minecraft(libs.platform.fabric.minecraft)
    compileOnly(libs.platform.fabric)
    // Uses 'implementation' so ClassTweaker still applies
    implementation(libs.platform.fabric.dependency.fabricApi)
    compileOnly(libs.platform.fabric.dependency.forgeConfigApiPort)
}
