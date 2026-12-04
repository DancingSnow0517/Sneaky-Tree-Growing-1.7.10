plugins {
    id("java-library")
    id("eclipse")
    id("com.gtnewhorizons.retrofuturagradle") version "2.0.6"
}

group = "net.qubikstudios"
// The jar name already carries the Minecraft version through archivesName, so the project
// version stays at the mod version to avoid "1.7.10-1.7.10-0.0.1-GTNH".
version = "0.0.1-GTNH"

base {
    archivesName.set("sneaky_tree_growing-1.7.10")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(8))
        vendor.set(org.gradle.jvm.toolchain.JvmVendorSpec.AZUL)
    }
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

minecraft {
    mcVersion.set("1.7.10")
    username.set("Developer")
    extraRunJvmArguments.add("-ea:net.qubikstudios")
}

tasks.processResources.configure {
    // mcmod.info shows the full Minecraft-prefixed version, matching the in-game mod list.
    val displayVersion = "1.7.10-" + project.version
    inputs.property("version", displayVersion)
    inputs.property("mcversion", "1.7.10")
    filesMatching("mcmod.info") {
        expand(mapOf("version" to displayVersion, "mcversion" to "1.7.10"))
    }
}

repositories {
    maven {
        name = "CleanroomMC Maven"
        url = uri("https://maven.cleanroommc.com")
    }
    maven {
        name = "GTNH Maven"
        url = uri("https://nexus.gtnewhorizons.com/repository/public/")
    }
}

dependencies {
    // No hard dependencies. The mod only uses vanilla + Forge APIs.
}

tasks.named<Jar>("jar").configure {
    manifest {
        attributes(
            mapOf(
                "Specification-Title" to "Sneaky Tree Growing",
                "Specification-Vendor" to "Qubik Studios",
                "Specification-Version" to project.version,
                "Implementation-Title" to project.name,
                "Implementation-Version" to project.version,
                "Implementation-Vendor" to "Qubik Studios"
            )
        )
    }
}
