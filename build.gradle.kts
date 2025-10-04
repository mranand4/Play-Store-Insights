plugins {
    kotlin("jvm") version "2.1.20"
}

group = "com.shivansh"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.projectlombok:lombok:1.18.42")
    implementation("org.seleniumhq.selenium:selenium-java:4.30.0")
    implementation("org.jsoup:jsoup:1.20.1")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}