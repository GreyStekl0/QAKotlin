// Настройки управления плагинами (где Gradle ищет плагины).
pluginManagement {
    repositories {
        // Репозиторий Google ограничиваем группами, чтобы ускорить разрешение.
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        // Центральный репозиторий библиотек.
        mavenCentral()
        // Портал плагинов Gradle.
        gradlePluginPortal()
    }
}

// Настройки разрешения зависимостей для всех модулей.
dependencyResolutionManagement {
    // Запрещаем локальные репозитории в build.gradle модулей.
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// Имя корневого проекта.
rootProject.name = "QAKotlin"

// Подключаем модули (subprojects).
include("extensions")
include("coroutine")

include("Exceptions")
include("generics")