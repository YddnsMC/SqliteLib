plugins {
    id("fabric-loom")
}

dependencies {
    minecraft("com.mojang:minecraft:1.20.1")
    mappings(loom.officialMojangMappings())

    modImplementation("net.fabricmc:fabric-loader:0.18.3")
}

tasks {
    processResources {
        filteringCharset = Charsets.UTF_8.name()

        filesMatching("fabric.mod.json") {
            expand(project.properties)
        }
    }
}
