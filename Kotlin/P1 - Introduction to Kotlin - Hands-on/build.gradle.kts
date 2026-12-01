plugins {
    kotlin("jvm") version "1.9.24" apply false
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "application")
    
    repositories {
        mavenCentral()
    }

    configure<JavaApplication> {
        mainClass.set("LatihanKt")
    }
}
