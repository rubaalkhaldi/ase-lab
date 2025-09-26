plugins {
    `java-library`
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // api: these dependencies will also be included transitively in subprojects that depend on this one
    api(project(":lib"))
    api(libs.slf4j.api)

    // enough to set it for just tests
    testRuntimeOnly(libs.slf4j.log4j.impl)

    testImplementation(libs.junit.jupiter.core)
    testRuntimeOnly(libs.junit.jupiter.engine)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.test {
    useJUnitPlatform()
    testLogging.showStandardStreams = true
}