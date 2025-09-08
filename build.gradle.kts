import org.gradle.jvm.tasks.Jar
import org.gradle.kotlin.dsl.sourceSets
import org.spongepowered.asm.gradle.plugins.MixinExtension
import java.text.SimpleDateFormat
import java.util.*

sourceSets {
    main {
        java.srcDir("src/main/java")
        java.srcDir("src/generated/java")
        resources.srcDir("src/main/resources")
        resources.srcDir("src/generated/resources")
    }
}

val generator by sourceSets.creating {
    java.srcDir("src/generator/java")
    resources.srcDir("src/generator/resources")
}
val generatorImplementation by configurations.getting {
    extendsFrom(configurations.implementation.get())
}

buildscript {
    repositories {
        // These repositories are only for Gradle plugins, put any other repositories in the repository block further below
        maven("https://repo.spongepowered.org/repository/maven-public/")
        mavenCentral()
    }
    dependencies {
        classpath("org.spongepowered:mixingradle:0.7-SNAPSHOT")
    }
}

plugins {
    eclipse
    idea
    id("net.minecraftforge.gradle") version "[6.0.16,6.2)"
}

apply(plugin = "org.spongepowered.mixin")

group = project.property("mod_group_id")!!
version = project.property("mod_version")!!

base {
    archivesName.set(project.property("mod_id")!!.toString())
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

minecraft {
    mappings(mapOf(
        "channel" to project.property("mapping_channel"),
        "version" to project.property("mapping_version")
    ))

    copyIdeResources.set(true)

    runs {
        configureEach {
            workingDirectory(project.file("run"))

            property("forge.logging.markers", "REGISTRIES")
            property("forge.logging.console.level", "debug")

            mods {
                create(project.property("mod_id")!!.toString()) {
                    source(sourceSets["main"])
                }
            }
        }

        create("client") {
            property("forge.enabledGameTestNamespaces", project.property("mod_id").toString())
            args("--username", "TheMyster1ous")
        }

        create("server") {
            property("forge.enabledGameTestNamespaces", project.property("mod_id").toString())
            args("--nogui")
        }

        create("gameTestServer") {
            property("forge.enabledGameTestNamespaces", project.property("mod_id").toString())
        }

        create("data") {
            workingDirectory(project.file("run-data"))
            args(
                "--mod", project.property("mod_id")!!,
                "--all",
                "--output", file("src/generated/resources/"),
                "--existing", file("src/main/resources/")
            )
        }
    }
}


extensions.configure<MixinExtension>("mixin") {
    add(sourceSets["main"], "${project.property("mod_id")}.refmap.json")
    config("${project.property("mod_id")}.mixins.json")
    debug = true
}

repositories {
    flatDir {
        dir("mods")
    }
    maven("https://modmaven.dev") {
        name = "ModMaven"
    }
}

dependencies {
    "minecraft"("net.minecraftforge:forge:${project.property("minecraft_version")}-${project.property("forge_version")}")

    runtimeOnly(fg.deobf("blank:jei-1.20.1-forge:15.20.0.112"))
    runtimeOnly(fg.deobf("blank:jecharacters-${project.property("minecraft_version")}:4.4.1"))
    runtimeOnly(fg.deobf("blank:guideme:20.1.11"))
    runtimeOnly(fg.deobf("blank:appliedenergistics2-forge:15.4.5"))
    runtimeOnly(fg.deobf("blank:Jade-1.20.1-Forge:11.13.1"))
    runtimeOnly(fg.deobf("blank:JadeAddons-1.20.1-Forge:5.5.0"))
    runtimeOnly(fg.deobf("blank:create-1.20.1:6.0.6"))

    compileOnly(fg.deobf("blank:create-1.20.1:6.0.6"))
    compileOnly(fg.deobf("blank:Jade-1.20.1-Forge:11.13.1"))

    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.spongepowered:mixin:0.8.5:processor")

    generatorImplementation("com.squareup:javapoet:1.13.0")
    generatorImplementation("com.google.code.gson:gson:2.10.1")
}

tasks.named<ProcessResources>("processResources") {
    val replaceProperties = mapOf(
        "minecraft_version" to project.property("minecraft_version"),
        "minecraft_version_range" to project.property("minecraft_version_range"),
        "forge_version" to project.property("forge_version"),
        "forge_version_range" to project.property("forge_version_range"),
        "loader_version_range" to project.property("loader_version_range"),
        "mod_id" to project.property("mod_id"),
        "mod_name" to project.property("mod_name"),
        "mod_license" to project.property("mod_license"),
        "mod_version" to project.property("mod_version"),
        "mod_authors" to project.property("mod_authors"),
        "mod_description" to project.property("mod_description")
    )

    inputs.properties(replaceProperties)

    filesMatching(listOf("META-INF/mods.toml", "pack.mcmeta")) {
        expand(replaceProperties + mapOf("project" to project))
    }
}

tasks.named<Jar>("jar") {
    manifest {
        attributes(
            "Specification-Title" to project.property("mod_id").toString(),
            "Specification-Vendor" to project.property("mod_authors").toString(),
            "Specification-Version" to "1",
            "Implementation-Title" to project.name,
            "Implementation-Version" to archiveVersion.get(),
            "Implementation-Vendor" to project.property("mod_authors").toString(),
            "Implementation-Timestamp" to SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ").format(Date())
        )
    }
}

tasks.register<JavaExec>("runGenerator") {
    group = "generation"
    description = "Runs the code generator."

    classpath = generator.runtimeClasspath
    mainClass.set("GeneratorMain")
    args(
        "src/generator/resources/models", "src/generated/java/"
    )
    doFirst {
        file("src/generated/java/").mkdirs()
        file("src/generated/resources/").mkdirs()
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}
