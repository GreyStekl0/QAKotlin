package demo

import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.extension.*
import java.lang.reflect.Method

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           EXTENSION API — ЗАМЕНА @Rule/@RunWith (НОВОЕ В JUNIT 5!)           ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 4: @Rule, @ClassRule, @RunWith — разные механизмы                     ║
 * ║  JUnit 5: Extension API — единый, мощный механизм расширения                 ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 *
 * Extension points:
 * - BeforeAllCallback / AfterAllCallback
 * - BeforeEachCallback / AfterEachCallback
 * - BeforeTestExecutionCallback / AfterTestExecutionCallback
 * - ParameterResolver
 * - TestExecutionExceptionHandler
 * - TestInstancePostProcessor
 * - TestWatcher
 * - и другие...
 */
@DisplayName("Extension API демонстрация")
class ExtensionsDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. ПРОСТОЕ РАСШИРЕНИЕ — ЛОГИРОВАНИЕ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * Extension для логирования lifecycle тестов
     */
    class LoggingExtension :
        BeforeAllCallback,
        AfterAllCallback,
        BeforeEachCallback,
        AfterEachCallback,
        BeforeTestExecutionCallback,
        AfterTestExecutionCallback {
        override fun beforeAll(context: ExtensionContext) {
            println("\n🚀 [LoggingExtension] Before ALL tests in ${context.displayName}")
        }

        override fun afterAll(context: ExtensionContext) {
            println("🏁 [LoggingExtension] After ALL tests in ${context.displayName}\n")
        }

        override fun beforeEach(context: ExtensionContext) {
            println("  ▶ [LoggingExtension] Before: ${context.displayName}")
        }

        override fun afterEach(context: ExtensionContext) {
            println("  ◀ [LoggingExtension] After: ${context.displayName}")
        }

        override fun beforeTestExecution(context: ExtensionContext) {
            println("    ⏱ [LoggingExtension] Test starting...")
        }

        override fun afterTestExecution(context: ExtensionContext) {
            println("    ⏱ [LoggingExtension] Test finished")
        }
    }

    @Test
    @ExtendWith(LoggingExtension::class)
    @DisplayName("Тест с LoggingExtension")
    fun `test with logging extension`() {
        println("      [Test] Executing test logic")
        assertTrue(true)
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 2. TIMING EXTENSION — ИЗМЕРЕНИЕ ВРЕМЕНИ
// ════════════════════════════════════════════════════════════════════════════

/**
 * Extension для измерения времени выполнения тестов
 */
class TimingExtension :
    BeforeTestExecutionCallback,
    AfterTestExecutionCallback {
    companion object {
        private const val START_TIME = "start_time"
    }

    override fun beforeTestExecution(context: ExtensionContext) {
        getStore(context).put(START_TIME, System.currentTimeMillis())
    }

    override fun afterTestExecution(context: ExtensionContext) {
        val startTime = getStore(context).get(START_TIME, Long::class.java)
        val duration = System.currentTimeMillis() - startTime
        println("  ⏱ ${context.displayName} took ${duration}ms")
    }

    private fun getStore(context: ExtensionContext): ExtensionContext.Store =
        context.getStore(ExtensionContext.Namespace.create(javaClass, context.requiredTestMethod))
}

@ExtendWith(TimingExtension::class)
@DisplayName("Тесты с измерением времени")
class TimingExtensionDemo {
    @Test
    @DisplayName("Быстрый тест")
    fun `fast test`() {
        Thread.sleep(10)
    }

    @Test
    @DisplayName("Медленный тест")
    fun `slow test`() {
        Thread.sleep(100)
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 3. RETRY EXTENSION — ПОВТОР УПАВШИХ ТЕСТОВ
// ════════════════════════════════════════════════════════════════════════════

/**
 * Аннотация для указания количества повторов
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class RetryOnFailure(
    val times: Int = 3,
)

/**
 * Extension для повтора упавших тестов
 */
class RetryExtension : TestExecutionExceptionHandler {
    override fun handleTestExecutionException(
        context: ExtensionContext,
        throwable: Throwable,
    ) {
        val retryAnnotation = context.requiredTestMethod.getAnnotation(RetryOnFailure::class.java)
        val maxRetries = retryAnnotation?.times ?: 0

        if (maxRetries == 0) throw throwable

        var lastException: Throwable = throwable
        repeat(maxRetries) { attempt ->
            try {
                println("  🔄 Retry attempt ${attempt + 1}/$maxRetries")
                // В реальности нужно заново выполнить тест
                // Здесь просто демонстрация
                return // Успех
            } catch (e: Throwable) {
                lastException = e
            }
        }
        throw lastException
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 4. PARAMETER RESOLVER — ИНЪЕКЦИЯ ПАРАМЕТРОВ
// ════════════════════════════════════════════════════════════════════════════

/**
 * Класс для инъекции
 */
class TestDatabase(
    val name: String = "test_db",
) {
    fun connect() = println("  📦 Connected to $name")

    fun disconnect() = println("  📦 Disconnected from $name")
}

/**
 * Extension для инъекции TestDatabase
 */
class DatabaseExtension :
    ParameterResolver,
    BeforeEachCallback,
    AfterEachCallback {
    private var database: TestDatabase? = null

    override fun supportsParameter(
        parameterContext: ParameterContext,
        extensionContext: ExtensionContext,
    ): Boolean = parameterContext.parameter.type == TestDatabase::class.java

    override fun resolveParameter(
        parameterContext: ParameterContext,
        extensionContext: ExtensionContext,
    ): Any = database ?: throw IllegalStateException("Database not initialized")

    override fun beforeEach(context: ExtensionContext) {
        database = TestDatabase()
        database?.connect()
    }

    override fun afterEach(context: ExtensionContext) {
        database?.disconnect()
        database = null
    }
}

@ExtendWith(DatabaseExtension::class)
@DisplayName("Тесты с инъекцией параметров")
class ParameterResolverDemo {
    @Test
    @DisplayName("Тест с инъекцией TestDatabase")
    fun `test with injected database`(db: TestDatabase) {
        println("  [Test] Using database: ${db.name}")
        assertNotNull(db)
        assertEquals("test_db", db.name)
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 5. TEST WATCHER — НАБЛЮДАТЕЛЬ ЗА ТЕСТАМИ
// ════════════════════════════════════════════════════════════════════════════

/**
 * Extension для отслеживания результатов тестов
 */
class TestResultExtension : TestWatcher {
    override fun testSuccessful(context: ExtensionContext) {
        println("  ✅ PASSED: ${context.displayName}")
    }

    override fun testFailed(
        context: ExtensionContext,
        cause: Throwable,
    ) {
        println("  ❌ FAILED: ${context.displayName} - ${cause.message}")
    }

    override fun testAborted(
        context: ExtensionContext,
        cause: Throwable,
    ) {
        println("  ⏭ ABORTED: ${context.displayName}")
    }

    override fun testDisabled(
        context: ExtensionContext,
        reason: java.util.Optional<String>,
    ) {
        println("  🚫 DISABLED: ${context.displayName} - ${reason.orElse("no reason")}")
    }
}

@ExtendWith(TestResultExtension::class)
@DisplayName("Тесты с TestWatcher")
class TestWatcherDemo {
    @Test
    @DisplayName("Успешный тест")
    fun `successful test`() {
        assertTrue(true)
    }

    @Test
    @Disabled("Демонстрация disabled")
    @DisplayName("Отключенный тест")
    fun `disabled test`() {
        fail<Unit>("Не должен выполняться")
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 6. COMPOSED EXTENSION — КОМБИНИРОВАНИЕ РАСШИРЕНИЙ
// ════════════════════════════════════════════════════════════════════════════

/**
 * Кастомная аннотация, объединяющая несколько extensions
 */
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@ExtendWith(TimingExtension::class, TestResultExtension::class)
annotation class FullMonitoring

@FullMonitoring
@DisplayName("Тесты с полным мониторингом")
class ComposedExtensionDemo {
    @Test
    @DisplayName("Тест с Timing + TestWatcher")
    fun `test with composed extensions`() {
        Thread.sleep(50)
        assertTrue(true)
    }
}
