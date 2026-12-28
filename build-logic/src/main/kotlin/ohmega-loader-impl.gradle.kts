import org.gradle.internal.extensions.stdlib.capitalized

plugins {
    id("ohmega-platform-impl")
    alias(libs.plugins.common.utility.modPublish)
}

val minecraftVersion: String = libs.versions.minecraft.asProvider().get()
val minecraftVersionRangeMin: String = libs.versions.minecraft.range.min.get()
val modVersion: String = libs.versions.mod.get()

// Fixes some strange behaviour
// Remove when project isolation viable
evaluationDependsOn(apiProject().path)

repositories {
    maven {
        name = "Modrinth"
        url = uri("https://api.modrinth.com/maven")
    }
}

dependencies {
    moduleDependency(this, commonImplProject())

    if (platformCommonUtilitySparkEnabledRuntime.toBoolean()) {
        runtimeOnly("maven.modrinth:spark:${libs.versions.platform.common.utility.spark.get()}-${project.parent?.name}")
    }
}

tasks.named<Jar> ("jar") {
    from(configurations.getByName("commonResources"))

    val parent: Project? = parent;

    if (parent != null) {
        val parentName: String = parent.name

        if (parentName != "common" && parentName != "fabric") {
            exclude("**/aw.accesswidener")
        }
    }

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.withType<JavaCompile>().configureEach {
    val configuration: Configuration = configurations.getByName("commonJava")

    dependsOn(configuration)
    source(configuration)
}

tasks.named<Jar> ("sourcesJar") {
    val commonImplProject: Project = commonImplProject()

    from(
            commonImplProject.sourceSets.main.get().allSource,
            commonImplProject.apiProject().sourceSets.main.get().allSource,
            apiProject().sourceSets.main.get().allSource)

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

if (rootProject.file("secrets.properties").exists()) {
    afterEvaluate {
        publishMods {
            val name: String = if (project.name == "neoforge") {
                "NeoForge"
            } else {
                project.name.capitalized()
            }

            changelog = modChanges.replace("| ", "+ ")
            displayName = "$modName $modVersion $name $minecraftVersion"

            file.set(tasks.named<Jar>("jar").flatMap {
                it.archiveFile
            })

            type = if (modVersion.contains("alpha")) {
                ALPHA
            } else if (modVersion.contains("beta")) {
                BETA
            } else {
                STABLE
            }

            additionalFiles.from(tasks.named<Jar>("sourcesJar").flatMap {
                it.archiveFile
            })

            modLoaders.add(project.name)

            var optionalDependencies: MutableList<String> = mutableListOf()

            if (project.name == "fabric") {
                if (compatFiguraEnabled.toBoolean()) {
                    // Use upstream Figura if applicable, else the/a fork
                    optionalDependencies.add("nofigura")
                }

                if (compatPolymerEnabled.toBoolean()) {
                    optionalDependencies.add("polymer")
                }
            }

            if (project.name != "forge") {
                if (compatJeiEnabled.toBoolean()) {
                    optionalDependencies.add("jei")
                }

                if (compatReiEnabled.toBoolean()) {
                    optionalDependencies.add("rei")
                }

                if (compatRrvEnabled.toBoolean()) {
                    optionalDependencies.add("rrv")
                }
            }

            curseforge {
                accessToken.set(findProperty("secretsCurseForgeToken").toString())
                client = true
                projectId = "889368"
                server = true

                javaVersions.add(JavaVersion.toVersion(libs.versions.configuration.java.get()))

                minecraftVersionRange {
                    start = minecraftVersionRangeMin
                    end = minecraftVersion
                }

                if (project.name == "fabric") {
                    requires("fabric-api")
                    requires("forge-config-api-port")

                    for (optionalDependency: String in optionalDependencies) {
                        optional(optionalDependency)
                    }
                }
            }

            modrinth {
                accessToken.set(findProperty("secretsModrinthToken").toString())
                projectId = "scvT0o5w"
                version = modVersion

                minecraftVersionRange {
                    start = minecraftVersionRangeMin
                    end = minecraftVersion
                }

                if (project.name == "fabric") {
                    requires("fabric-api")
                    requires("forge-config-api-port")

                    for (optionalDependency: String in optionalDependencies) {
                        optional(optionalDependency)
                    }
                }
            }
        }
    }
}
