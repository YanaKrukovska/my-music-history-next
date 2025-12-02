plugins {
    alias(libs.plugins.kotlinJvm)
    kotlin("plugin.spring") version "2.2.20"
    kotlin("plugin.serialization") version "2.2.20"

    application
}

group = "com.ritacle.mmhn"
version = "1.0.0"
application {
    mainClass.set("com.ritacle.mmhn.ApplicationKt")
    
}

dependencies {
    implementation(projects.shared)
    implementation(libs.logback)
    implementation(libs.spring.boot.starter.web)

    testImplementation(libs.kotlin.testJunit)
    testImplementation(libs.spring.boot.starter.test)
}