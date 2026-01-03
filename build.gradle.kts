// Корневой Gradle-скрипт: подключаем плагины через version catalog.
plugins {
    // Плагин Kotlin доступен модулям, но не применяется глобально.
    alias(libs.plugins.kotlin) apply false
    // Плагин применяется к проекту, но не доступен модулям.
    alias(libs.plugins.caupain)
}
