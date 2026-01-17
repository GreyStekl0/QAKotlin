package demo

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Демонстрация TestDispatcher:
 * - StandardTestDispatcher — требует явного продвижения времени
 * - UnconfinedTestDispatcher — выполняет корутины сразу (eager)
 * - Подмена Dispatchers.Main для тестов
 */
@OptIn(ExperimentalCoroutinesApi::class)
class TestDispatcherTest {
    private lateinit var testDispatcher: TestDispatcher

    @Before
    fun setUp() {
        testDispatcher = StandardTestDispatcher()
        // Подменяем Dispatchers.Main на тестовый диспетчер
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        // Обязательно сбрасываем после теста!
        Dispatchers.resetMain()
    }

    // ============================================================
    // 1. StandardTestDispatcher vs UnconfinedTestDispatcher
    // ============================================================

    @Test
    fun `StandardTestDispatcher - требует явного продвижения`() =
        runTest(StandardTestDispatcher()) {
            var executed = false

            launch {
                executed = true
            }

            // С StandardTestDispatcher корутина НЕ выполнится сразу
            assertFalse(executed)

            // Нужно явно продвинуть
            advanceUntilIdle()

            assertTrue(executed)
        }

    @Test
    fun `UnconfinedTestDispatcher - выполняет сразу (eager)`() =
        runTest(UnconfinedTestDispatcher()) {
            var executed = false

            launch {
                executed = true
            }

            // С UnconfinedTestDispatcher корутина выполняется сразу (eager dispatch)
            assertTrue(executed)
        }

    // ============================================================
    // 2. ИНЪЕКЦИЯ ДИСПЕТЧЕРА В ТЕСТИРУЕМЫЙ КЛАСС
    // ============================================================

    @Test
    fun `инъекция TestDispatcher в UserService`() =
        runTest {
            // Создаём сервис с тестовым диспетчером вместо Dispatchers.IO
            val service =
                UserService(
                    repository = UserRepository(),
                    dispatcher = StandardTestDispatcher(testScheduler),
                )

            val user = service.getUser(1)

            assertEquals("User1", user.name)
        }

    @Test
    fun `тестирование с подменой Dispatchers_Main`() =
        runTest {
            // testDispatcher уже установлен как Main в setUp()

            var result: String? = null

            // Код, который использует Dispatchers.Main
            launch(Dispatchers.Main) {
                delay(100)
                result = "Executed on Main"
            }

            advanceUntilIdle()

            assertEquals("Executed on Main", result)
        }

    // ============================================================
    // 3. ПАТТЕРН: КЛАСС С ИНЖЕКТИРУЕМЫМ ДИСПЕТЧЕРОМ
    // ============================================================

    /**
     * Рекомендуемый паттерн: передавать диспетчер как зависимость.
     */
    class DataProcessor(
        private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    ) {
        suspend fun process(data: String): String =
            withContext(dispatcher) {
                delay(500)
                data.uppercase()
            }
    }

    @Test
    fun `тестирование класса с инжектируемым диспетчером`() =
        runTest {
            val processor = DataProcessor(dispatcher = StandardTestDispatcher(testScheduler))

            val result = processor.process("hello")

            assertEquals("HELLO", result)
        }
}
