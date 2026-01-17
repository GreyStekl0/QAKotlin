package demo

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Демонстрация базовых возможностей kotlinx-coroutines-test:
 * - runTest — запуск suspend-функций в тестах
 * - Виртуальное время — мгновенное выполнение delay()
 * - advanceTimeBy, advanceUntilIdle, runCurrent
 */
@OptIn(ExperimentalCoroutinesApi::class)
class CoroutinesBasicsTest {
    // ============================================================
    // 1. runTest — ОСНОВА ТЕСТИРОВАНИЯ КОРУТИН
    // ============================================================

    @Test
    fun `runTest - запускает suspend-функцию`() =
        runTest {
            // runTest создаёт TestScope с TestDispatcher
            // delay() выполняется мгновенно (виртуальное время)

            val result = fetchData()

            assertEquals("Data loaded", result)
        }

    @Test
    fun `runTest - delay выполняется мгновенно`() =
        runTest {
            val startTime = currentTime

            delay(10_000) // 10 секунд — но выполнится мгновенно!

            val endTime = currentTime

            // Виртуальное время прошло, но реальное — нет
            assertEquals(10_000L, endTime - startTime)
        }

    // ============================================================
    // 2. УПРАВЛЕНИЕ ВИРТУАЛЬНЫМ ВРЕМЕНЕМ
    // ============================================================

    @Test
    fun `advanceTimeBy - продвигаем время на указанное количество миллисекунд`() =
        runTest {
            var counter = 0

            // Запускаем корутину, которая инкрементирует counter каждую секунду
            launch {
                repeat(5) {
                    delay(1000)
                    counter++
                }
            }

            // Время ещё не продвинулось — counter = 0
            assertEquals(0, counter)

            // Продвигаем на 2.5 секунды
            advanceTimeBy(2500)

            // Прошло 2 полных секунды — counter = 2
            assertEquals(2, counter)

            // Продвигаем до конца
            advanceUntilIdle()

            assertEquals(5, counter)
        }

    @Test
    fun `runCurrent - выполняет только готовые задачи без продвижения времени`() =
        runTest {
            var executed = false

            launch {
                executed = true // Сразу готова к выполнению (нет delay)
            }

            // Корутина запущена, но ещё не выполнена
            assertFalse(executed)

            // runCurrent выполняет задачи, которые готовы СЕЙЧАС
            runCurrent()

            assertTrue(executed)
        }

    @Test
    fun `advanceUntilIdle - выполняет все корутины до завершения`() =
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

            // Ничего ещё не выполнено
            assertTrue(results.isEmpty())

            // Выполняем все до конца
            advanceUntilIdle()

            assertEquals(listOf(1, 2, 3), results)
            assertEquals(300L, currentTime) // Виртуальное время = 300ms
        }

    // ============================================================
    // 3. ТЕСТИРОВАНИЕ SUSPEND-ФУНКЦИЙ
    // ============================================================

    @Test
    fun `тестирование UserRepository - delay пропускается`() =
        runTest {
            val repository = UserRepository()

            // fetchUser содержит delay(1000), но выполнится мгновенно
            val user = repository.fetchUser(42)

            assertEquals(42L, user.id)
            assertEquals("User42", user.name)
            assertEquals(1000L, currentTime) // Виртуальное время = 1000ms
        }

    @Test
    fun `тестирование нескольких последовательных вызовов`() =
        runTest {
            val repository = UserRepository()

            val user1 = repository.fetchUser(1) // +1000ms
            val user2 = repository.fetchUser(2) // +1000ms
            val saved = repository.saveUser(user1) // +500ms

            assertEquals("User1", user1.name)
            assertEquals("User2", user2.name)
            assertTrue(saved)
            assertEquals(2500L, currentTime) // 1000 + 1000 + 500
        }

    // ============================================================
    // 4. ПАРАЛЛЕЛЬНЫЕ КОРУТИНЫ
    // ============================================================

    @Test
    fun `параллельные корутины с разными задержками`() =
        runTest {
            val results = mutableListOf<String>()

            launch {
                delay(300)
                results.add("slow")
            }
            launch {
                delay(100)
                results.add("fast")
            }
            launch {
                delay(200)
                results.add("medium")
            }

            advanceUntilIdle()

            // Результаты в порядке завершения
            assertEquals(listOf("fast", "medium", "slow"), results)
        }

    // ============================================================
    // ВСПОМОГАТЕЛЬНЫЕ ФУНКЦИИ
    // ============================================================

    private suspend fun fetchData(): String {
        delay(1000) // Имитация сетевого запроса
        return "Data loaded"
    }
}
