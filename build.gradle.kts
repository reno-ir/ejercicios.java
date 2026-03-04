plugins {
    id("java")
}

group = "com.fundamental.structures"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    // Forzar uso de Java 21 mediante toolchain (asegura reproducibilidad en CI/IDE)
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}