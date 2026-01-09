pluginManagement {
    plugins {
        id("fabric-loom") version "1.14.9"
        kotlin("jvm") version "2.3.0"
    }

    repositories {
        mavenCentral()
        maven("https://maven.fabricmc.net/")
    }
}

include("sqlitelib-api")
include("sqlitelib-core")
include("sqlitelib-fabric")
rootProject.name = "SqliteLib"
