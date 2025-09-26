plugins {
    `java`
    application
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
    implementation(project(":logic")) // will include lib and slf4j implicitly
    implementation(libs.picocli)
    
    runtimeOnly(libs.slf4j.logback.impl) // using the logback logger implementation

    testImplementation(libs.junit.jupiter.core)
    testRuntimeOnly(libs.junit.jupiter.engine)
    testRuntimeOnly(libs.junit.platform.launcher)
}

application {
    mainClass = "hu.bme.mit.ase.shingler.similarity.SimilarityApp"
}

tasks.test {
    useJUnitPlatform()
    testLogging.showStandardStreams = true
}