package demo

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.platform.commons.util.ReflectionUtils

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           ЕДИНОЕ ВЕРСИОНИРОВАНИЕ (НОВОЕ В JUNIT 6!)                          ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 5: Platform 1.x.x, Jupiter 5.x.x, Vintage 5.x.x — путаница!           ║
 * ║  JUnit 6: Все компоненты имеют версию 6.x.x — единообразие!                  ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 *
 * Было (JUnit 5):
 *   junit-platform-engine:1.10.0
 *   junit-jupiter-engine:5.10.0
 *   junit-vintage-engine:5.10.0
 *
 * Стало (JUnit 6):
 *   junit-platform-engine:6.0.0
 *   junit-jupiter-engine:6.0.0
 *   junit-vintage-engine:6.0.0
 *
 * Преимущества:
 * - Нет путаницы с версиями
 * - Проще управлять зависимостями
 * - BOM работает интуитивно
 */
@DisplayName("Единое версионирование в JUnit 6")
class UnifiedVersioningDemo {
    @Test
    @DisplayName("Все компоненты JUnit 6 имеют версию 6.x.x")
    fun `unified versioning demonstration`() {
        // В JUnit 6 все артефакты имеют одну мажорную версию
        // Это упрощает управление зависимостями

        /*
         * build.gradle.kts (JUnit 5 — было):
         *
         * testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
         * // Но platform был 1.10.0 — путаница!
         *
         * build.gradle.kts (JUnit 6 — стало):
         *
         * testImplementation(platform("org.junit:junit-bom:6.0.0"))
         * testImplementation("org.junit.jupiter:junit-jupiter")
         * // Все артефакты: 6.0.0 — просто и понятно!
         */

        assertTrue(true, "Единое версионирование упрощает жизнь")
    }

    @Test
    @DisplayName("BOM управляет всеми версиями единообразно")
    fun `bom manages all versions`() {
        // С JUnit 6 достаточно указать BOM один раз
        // и все зависимости будут согласованы

        /*
         * dependencies {
         *     testImplementation(platform("org.junit:junit-bom:6.0.1"))
         *     testImplementation("org.junit.jupiter:junit-jupiter-api")
         *     testImplementation("org.junit.jupiter:junit-jupiter-params")
         *     testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
         *     testRuntimeOnly("org.junit.platform:junit-platform-launcher")
         *     // Все будут 6.0.1!
         * }
         */

        assertTrue(true)
    }
}
