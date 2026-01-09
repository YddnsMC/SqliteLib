plugins {
    id("fabric-loom") apply false
}

subprojects {
    apply(plugin = "java")

    repositories {
        mavenCentral()
        mavenLocal()
        maven("https://jitpack.io")
    }
}

allprojects {
    tasks {
        withType<JavaCompile> {
            options.encoding = "UTF-8"
            targetCompatibility = "21"
            sourceCompatibility = "21"
        }
    }
}
