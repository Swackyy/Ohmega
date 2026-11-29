plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()

    maven {
        name = "Fabric"
        url = uri("https://maven.fabricmc.net")
    }
}
