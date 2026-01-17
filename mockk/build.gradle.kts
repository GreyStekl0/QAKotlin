plugins {
    kotlin("jvm")
}

repositories {
    mavenCentral()
}

dependencies {
    // JUnit 4
    testImplementation("junit:junit:4.13.2")

    // MockK - Kotlin-native mocking library
    testImplementation("io.mockk:mockk:1.14.7")
}

tasks.test {
    useJUnit() // JUnit 4

    // Для поддержки Java 25 (ByteBuddy experimental mode)
    jvmArgs("-Dnet.bytebuddy.experimental=true")
}
