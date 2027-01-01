plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://repo.extendedclip.com/releases/")
}

paperPlugin {
    paper(libs.paper.api)
    paperDescriptor()
    jarName = "Scoreboard-${project.version}"
}

dependencies {
    compileOnly(libs.configurate.yaml)
    compileOnly(libs.placeholder.api)
    implementation(libs.mcmsgdef)
}

tasks.processResources {
    // The loader downloads the same Configurate version that the plugin is compiled against.
    val configurateVersion = libs.versions.configurate.get()
    inputs.property("configurateVersion", configurateVersion)
    filesMatching("configurate-yaml-version.txt") {
        expand("version" to configurateVersion)
    }
}
