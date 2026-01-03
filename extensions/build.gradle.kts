plugins {
    alias(libs.plugins.kotlin)
}

group = "org.example"
version = "unspecified"

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
