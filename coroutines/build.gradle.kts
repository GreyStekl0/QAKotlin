plugins {
    kotlin("jvm")
}

repositories {
    mavenCentral()
}

dependencies {
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.1")

    // JUnit 4
    testImplementation("junit:junit:4.13.2")

    // Coroutines Test — основная библиотека для тестирования корутин
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.1")
}

tasks.test {
    useJUnit()
}
