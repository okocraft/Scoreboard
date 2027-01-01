plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        content {
            includeGroup("org.geysermc.configurate")
        }
    }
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
