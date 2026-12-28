import groovy.util.Node
import groovy.util.NodeList
import org.gradle.internal.extensions.stdlib.capitalized

plugins {
    id("ohmega-module")
    `maven-publish`
    signing
}

val extraMixinConfigs: MutableList<String> = mutableListOf()

extra.set("ohmegaPlatformExtraMixinConfigs", extraMixinConfigs)
base.archivesName.set("${modId}-${project.name}")

tasks.withType<GenerateModuleMetadata>().configureEach {
    enabled = false
}

tasks.named<Jar> ("javadocJar") {
    archiveClassifier = "javadoc-unused"
}

tasks.register<Jar> ("pseudoJavadocJar") {
    description = "Produces an empty Javadoc Jar to reduce publication size"
    archiveClassifier = "javadoc"
}

tasks.withType<ProcessResources>().configureEach {
    var extraMixinConfigsProcessed = ""

    for (config: String in extraMixinConfigs) {
        if (project.name == "fabric") {
            extraMixinConfigsProcessed += ",\"$config\"\n"
        } else if (project.name == "neoforge") {
            extraMixinConfigsProcessed += "[[mixins]]\nconfig=\"$config\"\n"
        }
    }

    var modDescription: String = modDescriptionSummary

    if (project.name == "forge") {
        modDescription += """
                $modDescriptionSectionCrowdin: $modUrlCrowdin
                $modDescriptionSectionDiscord: $modUrlDiscord
                $modDescriptionSectionSource: $modUrlGithub
                $modDescriptionSectionWiki: $modUrlWiki"""
    }

    if (modChanges.isNotEmpty()) {
        modDescription += "\n\nChanges this version:\n$modChanges"
    }

    if (project.name == "fabric") {
        modDescription = modDescription.replace("\n", "\\n").replace("\"", "\\\"")
    }

    val modLoaderMetaReplacements: Map<String, String> = mapOf(
        "configurationJavaVersion"                               to libs.versions.configuration.java.get(),
        "extraMixinConfigs"                                      to extraMixinConfigsProcessed,
        "minecraftVersionRangeMax"                               to libs.versions.minecraft.asProvider().get(),
        "minecraftVersionRangeMin"                               to libs.versions.minecraft.range.min.get(),
        "modAuthors"                                             to modAuthors,
        "modChanges"                                             to modChanges,
        "modLicense"                                             to modLicense,
        "modDescription"                                         to modDescription,
        "modName"                                                to modName,
        "modUrlCrowdin"                                          to modUrlCrowdin,
        "modUrlCurseforge"                                       to modUrlCurseforge,
        "modUrlDiscord"                                          to modUrlDiscord,
        "modUrlGithub"                                           to modUrlGithub,
        "modId"                                                  to modId,
        "modUrlModrinth"                                         to modUrlModrinth,
        "modUrlWiki"                                             to modUrlWiki,
        "modVersion"                                             to libs.versions.mod.get(),
        "platformFabricDependencyForgeConfigApiPortVersionRange" to libs.versions.platform.fabric.dependency.forgeConfigApiPort.range.get(),
        "platformFabricVersionRange"                             to libs.versions.platform.fabric.range.get(),
        "platformForgeVersion"                                   to libs.versions.platform.forge.asProvider().get(),
        "platformForgeVersionRange"                              to libs.versions.platform.forge.range.get(),
        "platformNeoforgeVersion"                                to libs.versions.platform.neoforge.asProvider().get(),
        "platformNeoforgeVersionRange"                           to libs.versions.platform.neoforge.range.get()
    )

    val modPackMetaReplacements: Map<String, String> = mapOf(
        "minecraftPackFormatVersionRangeMax" to libs.versions.minecraft.packFormat.range.max.get(),
        "minecraftPackFormatVersionRangeMin" to libs.versions.minecraft.packFormat.range.min.get(),
    )

    inputs.properties(modLoaderMetaReplacements)
    inputs.properties(modPackMetaReplacements)

    filesMatching (listOf("fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml")) {
        expand(modLoaderMetaReplacements)
    }

    filesMatching (listOf("pack.mcmeta", "resourcepacks/*/pack.mcmeta")) {
        expand(modPackMetaReplacements)
    }

    from(configurations.getByName("commonResources"))
    // Fixes Forge and NeoForge not pulling in generated resources
    from(commonImplProject().file("src/main/generated"))

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

if (rootDir.resolve("secrets.properties").exists()) {
    afterEvaluate {
        publishing {
            publications {
                create<MavenPublication> ("maven") {
                    artifactId = base.archivesName.get()

                    from(components.getByName("java"))
                    artifact(tasks.named("pseudoJavadocJar"))

                    artifacts.removeAll { artifact ->
                        artifact.classifier == "javadoc-unused"
                    }

                    pom {
                        name = "$modName ${project.name.capitalized()}"
                        description = modDescriptionSummary
                        url = modUrlGithub

                        developers {
                            developer {
                                id = "swackyy"
                                name = modAuthors
                            }
                        }

                        licenses {
                            //noinspection GroovyAssignabilityCheck
                            license {
                                name = modLicense
                            }
                        }

                        withXml {
                            (asNode().get("dependencies") as NodeList?)?.getAt("dependency")?.filterIsInstance<Node>()?.forEach { dep ->
                                val groupId: String = (dep.get("groupId") as NodeList).text()
                                val artifactId: String = (dep.get("artifactId") as NodeList).text()

                                if (
                                    artifactId.contains("architectury")           ||
                                    artifactId.contains("asm")                    ||
                                    groupId.contains("fabricmc")                  ||
                                    artifactId.contains("figura")                 ||
                                    artifactId.contains("jei")                    ||
                                    groupId.contains("minecraftforge")            ||
                                    artifactId.contains("modmenu")                ||
                                    artifactId.contains("nofigura")               ||
                                    artifactId.contains("polymer")                ||
                                    artifactId.contains("reliable-recipe-viewer") ||
                                    artifactId.contains("RoughlyEnoughItems")     ||
                                    artifactId.contains("sgui")                   ||
                                    artifactId.contains("spark")                  ||
                                    artifactId.contains("trinkets")) {
                                    dep.parent().remove(dep)
                                }
                            }
                        }
                    }

                    suppressPomMetadataWarningsFor("apiElements")
                    suppressPomMetadataWarningsFor("javadocElements")
                    suppressPomMetadataWarningsFor("runtimeElements")
                    suppressPomMetadataWarningsFor("sourcesElements")
                }
            }

            repositories {
                maven {
                    name = "Novatores"
                    url = uri("https://maven.novatores.net")

                    credentials {
                        username = findProperty("secretsNovatoresUsername").toString()
                        password = findProperty("secretsNovatoresPassword").toString()
                    }
                }
            }
        }

        plugins.withType<MavenPublishPlugin>().configureEach {
            signing {
                val id: String? = findProperty("secretsSigningId")?.toString()
                val key: String? = findProperty("secretsSigningKey")?.toString()
                val password: String? = findProperty("secretsSigningPassword")?.toString()

                if (id != null && key != null && password != null) {
                    useInMemoryPgpKeys(id, key, password)
                    sign(publishing.publications.getByName("maven"))
                } else {
                    System.err.println("Could not sign project ${project.name}")
                }
            }
        }
    }
}
