package demo

import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.condition.*

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           УСЛОВНОЕ ВЫПОЛНЕНИЕ ТЕСТОВ (НОВОЕ В JUNIT 5!)                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 4: Assume.assumeTrue() — единственный способ                          ║
 * ║  JUnit 5: Декларативные аннотации @EnabledIf, @DisabledOnOs и т.д.           ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@DisplayName("Условное выполнение тестов")
class ConditionalExecutionDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. @EnabledOnOs / @DisabledOnOs — ПО ОПЕРАЦИОННОЙ СИСТЕМЕ
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @EnabledOnOs(OS.LINUX)
    @DisplayName("Только для Linux")
    fun `runs only on Linux`() {
        println("Running on Linux!")
        assertTrue(true)
    }

    @Test
    @EnabledOnOs(OS.WINDOWS)
    @DisplayName("Только для Windows")
    fun `runs only on Windows`() {
        println("Running on Windows!")
        assertTrue(true)
    }

    @Test
    @EnabledOnOs(OS.MAC)
    @DisplayName("Только для macOS")
    fun `runs only on Mac`() {
        println("Running on macOS!")
        assertTrue(true)
    }

    @Test
    @DisabledOnOs(OS.WINDOWS)
    @DisplayName("НЕ запускается на Windows")
    fun `disabled on Windows`() {
        println("Not running on Windows")
        assertTrue(true)
    }

    @Test
    @EnabledOnOs(value = [OS.LINUX, OS.MAC])
    @DisplayName("Для Unix-подобных систем")
    fun `runs on Unix-like systems`() {
        println("Running on Linux or Mac")
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. @EnabledOnJre / @DisabledOnJre — ПО ВЕРСИИ JAVA
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @EnabledOnJre(JRE.JAVA_21)
    @DisplayName("Только для Java 21")
    fun `runs only on Java 21`() {
        println("Running on Java 21")
        assertTrue(true)
    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_17)
    @DisplayName("Для Java 17 и выше")
    fun `runs on Java 17+`() {
        println("Running on Java 17 or higher")
        assertTrue(true)
    }

    @Test
    @DisabledOnJre(JRE.JAVA_8)
    @DisplayName("НЕ запускается на Java 8")
    fun `disabled on Java 8`() {
        println("Not running on Java 8")
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. @EnabledIfEnvironmentVariable / @DisabledIfEnvironmentVariable
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @EnabledIfEnvironmentVariable(named = "CI", matches = "true")
    @DisplayName("Только в CI окружении")
    fun `runs only in CI`() {
        println("Running in CI environment")
        assertTrue(true)
    }

    @Test
    @DisabledIfEnvironmentVariable(named = "CI", matches = "true")
    @DisplayName("НЕ запускается в CI")
    fun `disabled in CI`() {
        println("Running locally, not in CI")
        assertTrue(true)
    }

    @Test
    @EnabledIfEnvironmentVariable(named = "USER", matches = ".*")
    @DisplayName("Если переменная USER существует")
    fun `runs if USER env var exists`() {
        println("USER = ${System.getenv("USER")}")
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. @EnabledIfSystemProperty / @DisabledIfSystemProperty
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*")
    @DisplayName("Только для 64-bit архитектуры")
    fun `runs on 64-bit architecture`() {
        println("Architecture: ${System.getProperty("os.arch")}")
        assertTrue(true)
    }

    @Test
    @EnabledIfSystemProperty(named = "java.vendor", matches = ".*Oracle.*|.*AdoptOpenJDK.*|.*Eclipse.*")
    @DisplayName("Для определённых вендоров JDK")
    fun `runs on specific JDK vendors`() {
        println("Vendor: ${System.getProperty("java.vendor")}")
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 5. @EnabledIf / @DisabledIf — КАСТОМНЫЕ УСЛОВИЯ
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @EnabledIf("customCondition")
    @DisplayName("С кастомным условием")
    fun `runs if custom condition is true`() {
        println("Custom condition passed!")
        assertTrue(true)
    }

    // Метод должен возвращать Boolean
    fun customCondition(): Boolean {
        return System.currentTimeMillis() % 2 == 0L // Пример: только в чётные миллисекунды
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 6. Assumptions — ПРОГРАММНЫЕ УСЛОВИЯ (КАК В JUNIT 4, НО УЛУЧШЕНО)
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Assumptions.assumeTrue")
    fun `test with assumptions`() {
        // Тест пропускается (не падает!), если условие false
        Assumptions.assumeTrue(System.getenv("RUN_INTEGRATION_TESTS") == "true") {
            "Integration tests are disabled"
        }

        println("Running integration test...")
        assertTrue(true)
    }

    @Test
    @DisplayName("Assumptions.assumingThat — условное выполнение части теста")
    fun `assumingThat for conditional assertions`() {
        val env = System.getenv("ENV") ?: "dev"

        // Эти assertions выполняются всегда
        assertTrue(true)

        // Эти assertions выполняются только если условие true
        Assumptions.assumingThat(env == "prod") {
            println("Production-specific checks")
            // Дополнительные проверки для prod
        }

        // Эти assertions выполняются всегда
        assertTrue(true)
    }
}

/**
 * Пример использования @Tag для фильтрации (замена @Category из JUnit 4)
 */
@DisplayName("Теги для фильтрации")
class TagsDemo {
    @Test
    @Tag("fast")
    @DisplayName("Быстрый тест")
    fun `fast test`() {
        assertTrue(true)
    }

    @Test
    @Tag("slow")
    @DisplayName("Медленный тест")
    fun `slow test`() {
        Thread.sleep(10)
        assertTrue(true)
    }

    @Test
    @Tag("integration")
    @Tag("database")
    @DisplayName("Интеграционный тест с БД")
    fun `integration database test`() {
        assertTrue(true)
    }
}

/**
 * Кастомная composed аннотация
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
@Tag("fast")
@Test
annotation class FastTest

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
@Tag("slow")
@Tag("integration")
@Test
annotation class IntegrationTest

@DisplayName("Кастомные composed аннотации")
class ComposedAnnotationsDemo {
    @FastTest
    @DisplayName("Тест с @FastTest")
    fun `fast test with composed annotation`() {
        assertTrue(true)
    }

    @IntegrationTest
    @DisplayName("Тест с @IntegrationTest")
    fun `integration test with composed annotation`() {
        assertTrue(true)
    }
}
