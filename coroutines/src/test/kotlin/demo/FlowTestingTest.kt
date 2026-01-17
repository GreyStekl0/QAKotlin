package demo

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

/**
 * Демонстрация тестирования Flow без сторонних библиотек.
 * Используем только kotlinx-coroutines-test и JUnit 4.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class FlowTestingTest {
    // ============================================================
    // 1. БАЗОВОЕ ТЕСТИРОВАНИЕ FLOW С toList()
    // ============================================================

    @Test
    fun `toList - собираем все элементы Flow в список`() =
        runTest {
            val flow = flowOf(1, 2, 3)

            val result = flow.toList()

            assertEquals(listOf(1, 2, 3), result)
        }

    @Test
    fun `тестирование CounterFlow`() =
        runTest {
            val result = CounterFlow.countTo(5, delayMs = 100).toList()

            assertEquals(listOf(1, 2, 3, 4, 5), result)
        }

    // ============================================================
    // 2. ТЕСТИРОВАНИЕ FLOW С ЗАДЕРЖКАМИ
    // ============================================================

    @Test
    fun `Flow с delay - виртуальное время`() =
        runTest {
            // delay в Flow выполняется мгновенно благодаря runTest
            val flow =
                flow {
                    emit(1)
                    kotlinx.coroutines.delay(1000)
                    emit(2)
                    kotlinx.coroutines.delay(1000)
                    emit(3)
                }

            val result = flow.toList()

            assertEquals(listOf(1, 2, 3), result)
        }

    // ============================================================
    // 3. ТЕСТИРОВАНИЕ ОШИБОК В FLOW
    // ============================================================

    @Test
    fun `catch - перехват ошибки в Flow`() =
        runTest {
            var caughtError: Throwable? = null

            val result =
                CounterFlow
                    .countWithError(failAt = 3)
                    .catch { e ->
                        caughtError = e
                        // Не эмитим ничего после ошибки
                    }.toList()

            // Получили элементы до ошибки
            assertEquals(listOf(1, 2), result)

            // Проверяем ошибку
            assertNotNull(caughtError)
            assertTrue(caughtError is IllegalStateException)
            assertEquals("Error at 3", caughtError?.message)
        }

    @Test
    fun `тестирование Flow который выбрасывает исключение`() =
        runTest {
            val errorFlow =
                flow<Int> {
                    throw RuntimeException("Flow error")
                }

            try {
                errorFlow.toList()
                fail("Ожидалось исключение")
            } catch (e: RuntimeException) {
                assertEquals("Flow error", e.message)
            }
        }

    // ============================================================
    // 4. ТЕСТИРОВАНИЕ ЧАСТИЧНОГО СБОРА (take)
    // ============================================================

    @Test
    fun `take - собираем только первые N элементов`() =
        runTest {
            val result = CounterFlow.countTo(100).take(3).toList()

            assertEquals(listOf(1, 2, 3), result)
        }

    // ============================================================
    // 5. ТЕСТИРОВАНИЕ FLOW С УСЛОВИЕМ ОСТАНОВКИ
    // ============================================================

    @Test
    fun `countUntil - Flow с условием остановки`() =
        runTest {
            // Эмитит числа пока не встретит условие
            val result = CounterFlow.countUntil { it > 5 }.toList()

            assertEquals(listOf(1, 2, 3, 4, 5), result)
        }

    // ============================================================
    // 6. РУЧНОЙ СБОР ЭЛЕМЕНТОВ
    // ============================================================

    @Test
    fun `collect - ручной сбор элементов`() =
        runTest {
            val collected = mutableListOf<Int>()

            flowOf(1, 2, 3).collect { value ->
                collected.add(value * 2)
            }

            assertEquals(listOf(2, 4, 6), collected)
        }

    @Test
    fun `тестирование порядка эмиссии`() =
        runTest {
            val emissions = mutableListOf<String>()

            flow {
                emissions.add("before 1")
                emit(1)
                emissions.add("after 1, before 2")
                emit(2)
                emissions.add("after 2")
            }.collect { }

            assertEquals(
                listOf("before 1", "after 1, before 2", "after 2"),
                emissions,
            )
        }

    // ============================================================
    // 7. ТЕСТИРОВАНИЕ ПУСТОГО FLOW
    // ============================================================

    @Test
    fun `пустой Flow`() =
        runTest {
            val emptyFlow = flow<Int> { }

            val result = emptyFlow.toList()

            assertTrue(result.isEmpty())
        }

    // ============================================================
    // 8. ТЕСТИРОВАНИЕ С FIRST / SINGLE
    // ============================================================

    @Test
    fun `first - получение первого элемента`() =
        runTest {
            val result = flowOf(1, 2, 3).first()

            assertEquals(1, result)
        }

    @Test
    fun `single - единственный элемент`() =
        runTest {
            val result = flowOf(42).single()

            assertEquals(42, result)
        }
}
