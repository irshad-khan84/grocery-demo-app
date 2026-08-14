plugins {
    kotlin("jvm") version "2.4.0"
    application
}

group = "com.example"
version = "0.1.0"

val http4kVersion = "6.57.1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.http4k:http4k-core:$http4kVersion")
    implementation("org.http4k:http4k-format-jackson:$http4kVersion")
    implementation("org.http4k:http4k-server-undertow:$http4kVersion")

    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass = "com.example.grocery.MainKt"
}

tasks.test {
    useJUnitPlatform()
}
