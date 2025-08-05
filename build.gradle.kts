plugins {
    kotlin("jvm") version "2.0.21"
    id("org.jlleitschuh.gradle.ktlint") version "12.1.1"
    application
}

group = "ags.auto.software"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.17.2")
    implementation("com.jsoizo:kotlin-csv:1.10.0")
    implementation("org.jcommander:jcommander:2.0")
    implementation("org.http4k:http4k-core:5.33.0.0")
    implementation("org.http4k:http4k-server-netty:5.33.0.0")
    implementation("org.http4k:http4k-format-jackson:5.33.0.0")
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass = "ags.auto.software.MainKt"
}
