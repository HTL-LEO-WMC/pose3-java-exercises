plugins {
    java
    application
    alias(libs.plugins.shadow)
}

group = "at.htlleonding"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(26)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.gson)
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

application {
    mainClass = "at.htlleonding.greeting.App"
}

tasks.test {
    useJUnitPlatform()
}
