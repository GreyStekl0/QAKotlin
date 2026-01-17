package demo

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           KOTLINX-COROUTINES-TEST — ПОЛНАЯ ДЕМОНСТРАЦИЯ                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Библиотека для тестирования корутин с виртуальным временем.                 ║
 * ║  Зависимость: org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.1           ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@OptIn(ExperimentalCoroutinesApi::class)
class CoroutinesTestLibraryDemo {
    /*
     * ┌──────────────────────────────────────────────────────────────────────────┐
     * │                        ОГЛАВЛЕНИЕ                                        │
     * ├──────────────────────────────────────────────────────────────────────────┤
     * │  1. runTest — основа тестирования корутин                                │
     * │  2. Виртуальное время — advanceTimeBy, advanceUntilIdle, runCurrent      │
     * │  3. TestDispatcher — StandardTestDispatcher vs UnconfinedTestDispatcher  │
     * │  4. Подмена Dispatchers.Main                                             │
     * │  5. TestScope и testScheduler                                            │
     * │  6. Тестирование Flow                                                    │
     * │  7. Тестирование исключений и отмены                                     │
     * │  8. backgroundScope для фоновых задач                                    │
     * └──────────────────────────────────────────────────────────────────────────┘
     */

    // ════════════════════════════════════════════════════════════════════════════
    // 1. runTest — ОСНОВА ТЕСТИРОВАНИЯ КОРУТИН
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * runTest {} — главная функция для тестирования suspend-функций.
     *
     * Особенности:
     * - Создаёт TestScope с TestDispatcher
     * - delay() выполняется мгновенно (виртуальное время)
     * - Автоматически продвигает время до завершения всех корутин
     */
    @Test
    fun `runTest - базовый пример`() =
        runTest {
            // Внутри runTest можно вызывать suspend-функции
            val result = fetchData()
            assertEquals("data", result)
        }

    @Test
    fun `runTest - delay выполняется мгновенно`() =
        runTest {
            val startTime = currentTime // currentTime — виртуальное время в мс

            delay(10_000) // 10 секунд задержки

            // Реальное время не прошло, но виртуальное — да
            assertEquals(10_000L, currentTime - startTime)
        }

    private suspend fun fetchData(): String {
        delay(1000)
        return "data"
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. ВИРТУАЛЬНОЕ ВРЕМЯ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * currentTime — текущее виртуальное время в миллисекундах
     */
    @Test
    fun `currentTime - виртуальное время`() =
        runTest {
            assertEquals(0L, currentTime)
            delay(500)
            assertEquals(500L, currentTime)
            delay(500)
            assertEquals(1000L, currentTime)
        }

    /**
     * advanceTimeBy(ms) — продвигает виртуальное время на указанное количество мс.
     * Выполняет все задачи, запланированные на это время.
     */
    @Test
    fun `advanceTimeBy - ручное продвижение времени`() =
        runTest {
            var counter = 0

            // Запускаем корутину, которая инкрементирует counter каждую секунду
            launch {
                repeat(5) {
                    delay(1000)
                    counter++
                }
            }

            assertEquals(0, counter) // Ещё ничего не выполнилось

            advanceTimeBy(2500) // Продвигаем на 2.5 секунды
            assertEquals(2, counter) // Прошло 2 полных секунды

            advanceTimeBy(3000) // Ещё 3 секунды
            assertEquals(5, counter) // Все 5 итераций завершены
        }

    /**
     * advanceUntilIdle() — продвигает время до завершения ВСЕХ корутин.
     */
    @Test
    fun `advanceUntilIdle - выполнить все до конца`() =
        runTest {
            val results = mutableListOf<Int>()

            launch {
                delay(100)
                results.add(1)
            }
            launch {
                delay(200)
                results.add(2)
            }
            launch {
                delay(300)
                results.add(3)
            }

            assertTrue(results.isEmpty()) // Ничего не выполнено

            advanceUntilIdle() // Выполняем всё

            assertEquals(listOf(1, 2, 3), results)
            assertEquals(300L, currentTime) // Время = максимальная задержка
        }

    /**
     * runCurrent() — выполняет только задачи, готовые к выполнению СЕЙЧАС.
     * Не продвигает виртуальное время.
     */
    @Test
    fun `runCurrent - выполнить готовые задачи`() =
        runTest {
            var immediate = false
            var delayed = false

            launch { immediate = true } // Готова сразу
            launch {
                delay(100)
                delayed = true
            } // Готова через 100мс

            runCurrent() // Выполняем только готовые

            assertTrue(immediate)
            assertFalse(delayed) // Ещё не готова
            assertEquals(0L, currentTime) // Время не продвинулось
        }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. TestDispatcher — ДВА ВИДА
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * StandardTestDispatcher (по умолчанию в runTest):
     * - Корутины НЕ выполняются сразу
     * - Требует явного продвижения времени (advanceUntilIdle, advanceTimeBy)
     * - Рекомендуется для большинства тестов
     */
    @Test
    fun `StandardTestDispatcher - требует явного продвижения`() =
        runTest {
            // runTest использует StandardTestDispatcher по умолчанию
            var executed = false

            launch {
                executed = true
            }

            assertFalse(executed) // Корутина запущена, но не выполнена!
            advanceUntilIdle()
            assertTrue(executed) // Теперь выполнена
        }

    /**
     * UnconfinedTestDispatcher:
     * - Корутины выполняются СРАЗУ (eager dispatch)
     * - Не нужно продвигать время для задач без delay
     * - Полезно для простых тестов
     */
    @Test
    fun `UnconfinedTestDispatcher - eager dispatch`() =
        runTest(UnconfinedTestDispatcher()) {
            var executed = false

            launch {
                executed = true
            }

            assertTrue(executed) // Выполнилась сразу!
        }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. ПОДМЕНА Dispatchers.Main
    // ════════════════════════════════════════════════════════════════════════════

    private lateinit var mainDispatcher: TestDispatcher

    @Before
    fun setUp() {
        mainDispatcher = StandardTestDispatcher()
        Dispatchers.setMain(mainDispatcher) // Подменяем Main
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain() // ОБЯЗАТЕЛЬНО сбрасываем!
    }

    /**
     * Dispatchers.setMain() позволяет подменить Dispatchers.Main на тестовый.
     * Важно: вызывать resetMain() в @After.
     */
    @Test
    fun `setMain - подмена Dispatchers_Main`() =
        runTest {
            var result: String? = null

            launch(Dispatchers.Main) {
                delay(100)
                result = "main"
            }

            advanceUntilIdle()
            assertEquals("main", result)
        }

    // ════════════════════════════════════════════════════════════════════════════
    // 5. TestScope И testScheduler
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * testScheduler — планировщик виртуального времени.
     * Можно передать в другие компоненты для синхронизации времени.
     */
    @Test
    fun `testScheduler - общий планировщик`() =
        runTest {
            // Создаём диспетчер с тем же планировщиком
            val customDispatcher = StandardTestDispatcher(testScheduler)

            var result = ""

            launch(customDispatcher) {
                delay(100)
                result = "done"
            }

            advanceUntilIdle() // Работает для обоих диспетчеров
            assertEquals("done", result)
        }

    /**
     * Инъекция диспетчера в тестируемый класс.
     */
    @Test
    fun `инъекция диспетчера в класс`() =
        runTest {
            class Worker(
                private val dispatcher: CoroutineDispatcher,
            ) {
                suspend fun doWork(): String =
                    withContext(dispatcher) {
                        delay(500)
                        "result"
                    }
            }

            val worker = Worker(StandardTestDispatcher(testScheduler))
            val result = worker.doWork()
            assertEquals("result", result)
        }

    // ════════════════════════════════════════════════════════════════════════════
    // 6. ТЕСТИРОВАНИЕ FLOW
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * toList() — простейший способ собрать все элементы Flow.
     */
    @Test
    fun `Flow toList - сбор всех элементов`() =
        runTest {
            val flow =
                flow {
                    emit(1)
                    delay(100)
                    emit(2)
                    delay(100)
                    emit(3)
                }

            val result = flow.toList()
            assertEquals(listOf(1, 2, 3), result)
        }

    /**
     * first(), single() — получение одного элемента.
     */
    @Test
    fun `Flow first и single`() =
        runTest {
            assertEquals(1, flowOf(1, 2, 3).first())
            assertEquals(42, flowOf(42).single())
        }

    /**
     * take() — ограничение количества элементов.
     */
    @Test
    fun `Flow take - ограничение количества`() =
        runTest {
            val infiniteFlow =
                flow {
                    var i = 1
                    while (true) {
                        emit(i++)
                        delay(10)
                    }
                }

            val result = infiniteFlow.take(5).toList()
            assertEquals(listOf(1, 2, 3, 4, 5), result)
        }

    /**
     * catch {} — перехват ошибок в Flow.
     */
    @Test
    fun `Flow catch - перехват ошибок`() =
        runTest {
            var caught: Throwable? = null

            val flow =
                flow {
                    emit(1)
                    emit(2)
                    throw IllegalStateException("error")
                }

            val result =
                flow
                    .catch { caught = it }
                    .toList()

            assertEquals(listOf(1, 2), result)
            assertTrue(caught is IllegalStateException)
        }

    // ════════════════════════════════════════════════════════════════════════════
    // 7. ТЕСТИРОВАНИЕ ИСКЛЮЧЕНИЙ И ОТМЕНЫ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * Тестирование исключений из suspend-функций.
     */
    @Test(expected = IllegalArgumentException::class)
    fun `исключение из suspend-функции`() =
        runTest {
            suspend fun failing() {
                delay(100)
                throw IllegalArgumentException("bad")
            }
            failing()
        }

    /**
     * Тестирование отмены корутины.
     */
    @Test
    fun `отмена корутины`() =
        runTest {
            var cancelled = false

            val job =
                launch {
                    try {
                        delay(Long.MAX_VALUE)
                    } catch (e: CancellationException) {
                        cancelled = true
                        throw e // Важно перебросить!
                    }
                }

            advanceTimeBy(100)
            job.cancel()
            advanceUntilIdle()

            assertTrue(cancelled)
            assertTrue(job.isCancelled)
        }

    /**
     * Тестирование таймаута.
     */
    @Test(expected = TimeoutCancellationException::class)
    fun `withTimeout - превышение таймаута`() =
        runTest {
            withTimeout(100) {
                delay(500)
            }
        }

    /**
     * async + supervisorScope для тестирования исключений.
     */
    @Test
    fun `async с исключением в supervisorScope`() =
        runTest {
            supervisorScope {
                val deferred =
                    async {
                        delay(100)
                        throw RuntimeException("async error")
                    }

                try {
                    deferred.await()
                    fail("Ожидалось исключение")
                } catch (e: RuntimeException) {
                    assertEquals("async error", e.message)
                }
            }
        }

    // ════════════════════════════════════════════════════════════════════════════
    // 8. backgroundScope ДЛЯ ФОНОВЫХ ЗАДАЧ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * backgroundScope — для корутин, которые должны работать "в фоне".
     * Они автоматически отменяются после завершения теста.
     */
    @Test
    fun `backgroundScope - фоновые задачи`() =
        runTest {
            val events = mutableListOf<String>()

            // Фоновая задача — не блокирует завершение теста
            backgroundScope.launch {
                while (true) {
                    delay(100)
                    events.add("tick")
                }
            }

            // Основная логика теста
            delay(350)

            assertEquals(listOf("tick", "tick", "tick"), events)
            // Тест завершается, backgroundScope отменяется автоматически
        }
}
