package demo

import org.junit.*
import org.junit.Assert.*
import org.junit.rules.ExternalResource
import org.junit.rules.TestRule
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import org.junit.runners.model.Statement

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║              КАСТОМНЫЕ RULES — СОЗДАНИЕ СОБСТВЕННЫХ ПРАВИЛ                   ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  TestRule, ExternalResource, TestWatcher — базовые классы для кастомных Rule ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
class CustomRulesDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. КАСТОМНЫЙ TestRule — полный контроль над выполнением теста
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * RetryRule — повторяет упавший тест указанное количество раз.
     */
    class RetryRule(
        private val retryCount: Int,
    ) : TestRule {
        override fun apply(
            base: Statement,
            description: Description,
        ): Statement {
            return object : Statement() {
                override fun evaluate() {
                    var lastException: Throwable? = null

                    for (attempt in 1..retryCount) {
                        try {
                            base.evaluate()
                            return // Тест прошёл — выходим
                        } catch (t: Throwable) {
                            lastException = t
                            println("  [RetryRule] Attempt $attempt/$retryCount failed: ${t.message}")
                        }
                    }

                    throw lastException ?: AssertionError("Test failed after $retryCount attempts")
                }
            }
        }
    }

    @Rule
    @JvmField
    val retryRule = RetryRule(3)

    private var attemptCounter = 0

    @Test
    fun `RetryRule - тест проходит со второй попытки`() {
        attemptCounter++
        println("  [Test] Attempt #$attemptCounter")

        // Проходит только со второй попытки
        if (attemptCounter < 2) {
            fail("Intentional failure on attempt $attemptCounter")
        }
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. ExternalResource — для управления внешними ресурсами
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * DatabaseRule — эмулирует подключение к БД.
     */
    class DatabaseRule : ExternalResource() {
        var connection: String? = null
            private set

        override fun before() {
            connection = "DB_CONNECTION_${System.currentTimeMillis()}"
            println("  [DatabaseRule] Connected: $connection")
        }

        override fun after() {
            println("  [DatabaseRule] Disconnected: $connection")
            connection = null
        }
    }

    @Rule
    @JvmField
    val databaseRule = DatabaseRule()

    @Test
    fun `ExternalResource - использование DatabaseRule`() {
        assertNotNull(databaseRule.connection)
        assertTrue(databaseRule.connection!!.startsWith("DB_CONNECTION_"))
        println("  [Test] Using connection: ${databaseRule.connection}")
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. TestWatcher — наблюдатель за тестами
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * LoggingRule — логирует начало, конец и результат каждого теста.
     */
    class LoggingRule : TestWatcher() {
        override fun starting(description: Description) {
            println("\n════════════════════════════════════════")
            println("▶ STARTING: ${description.methodName}")
            println("════════════════════════════════════════")
        }

        override fun succeeded(description: Description) {
            println("✅ PASSED: ${description.methodName}")
        }

        override fun failed(
            e: Throwable,
            description: Description,
        ) {
            println("❌ FAILED: ${description.methodName}")
            println("   Error: ${e.message}")
        }

        override fun skipped(
            e: org.junit.AssumptionViolatedException,
            description: Description,
        ) {
            println("⏭ SKIPPED: ${description.methodName}")
            println("   Reason: ${e.message}")
        }

        override fun finished(description: Description) {
            println("════════════════════════════════════════\n")
        }
    }

    @Rule
    @JvmField
    val loggingRule = LoggingRule()

    @Test
    fun `TestWatcher - успешный тест`() {
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. КОМБИНИРОВАНИЕ RULES С RuleChain
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * TimingRule — измеряет время выполнения теста.
     */
    class TimingRule : TestWatcher() {
        private var startTime: Long = 0

        override fun starting(description: Description) {
            startTime = System.currentTimeMillis()
        }

        override fun finished(description: Description) {
            val elapsed = System.currentTimeMillis() - startTime
            println("  [TimingRule] ${description.methodName} took ${elapsed}ms")
        }
    }

    @Rule
    @JvmField
    val timingRule = TimingRule()

    @Test
    fun `TimingRule - измерение времени`() {
        Thread.sleep(50)
        assertTrue(true)
    }
}

/**
 * Демонстрация @ClassRule — правило уровня класса.
 */
class ClassRuleDemo {
    companion object {
        /**
         * ServerRule — эмулирует запуск сервера один раз для всех тестов.
         */
        class ServerRule : ExternalResource() {
            var serverUrl: String? = null
                private set

            override fun before() {
                serverUrl = "http://localhost:8080"
                println("\n[ServerRule] Server started at $serverUrl")
            }

            override fun after() {
                println("[ServerRule] Server stopped")
                serverUrl = null
            }
        }

        /**
         * @ClassRule — применяется один раз для всего класса.
         */
        @ClassRule
        @JvmField
        val serverRule = ServerRule()
    }

    @Test
    fun `ClassRule - первый тест использует сервер`() {
        assertNotNull(serverRule.serverUrl)
        println("  [Test 1] Server URL: ${serverRule.serverUrl}")
    }

    @Test
    fun `ClassRule - второй тест тоже использует тот же сервер`() {
        assertNotNull(serverRule.serverUrl)
        println("  [Test 2] Server URL: ${serverRule.serverUrl}")
    }
}
