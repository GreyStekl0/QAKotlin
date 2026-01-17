plugins {
    kotlin("jvm")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))

    // JUnit 4
    testImplementation("junit:junit:4.13.2")

    // Hamcrest — расширенные matchers для assertThat
    testImplementation("org.hamcrest:hamcrest:3.0")
}

tasks.test {
    useJUnit()
}
