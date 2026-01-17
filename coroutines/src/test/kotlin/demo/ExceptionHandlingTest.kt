package demo

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withTimeout
import org.junit.Assert.*
import org.junit.Test

/**
 * Демонстрация тестирования исключений и отмены корутин.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class ExceptionHandlingTest {
    // ============================================================
    // 1. ТЕСТИРОВАНИЕ ИСКЛЮЧЕНИЙ В SUSPEND-ФУНКЦИЯХ
    // ============================================================

    @Test(expected = IllegalArgumentException::class)
    fun `suspend-функция выбрасывает исключение`() =
        runTest {
            failingFunction()
        }

    @Test
    fun `проверка сообщения исключения`() =
        runTest {
            try {
                failingFunction()
                fail("Ожидалось исключение")
            } catch (e: IllegalArgumentException) {
                assertEquals("Invalid input", e.message)
            }
        }

    // ============================================================
    // 2. ТЕСТИРОВАНИЕ TIMEOUT
    // ============================================================

    @Test(expected = kotlinx.coroutines.TimeoutCancellationException::class)
    fun `withTimeout - превышение таймаута`() =
        runTest {
            withTimeout(100) {
                delay(500) // Превысит таймаут
            }
        }

    @Test
    fun `тестирование успешного выполнения в рамках таймаута`() =
        runTest {
            val result =
                withTimeout(1000) {
                    delay(100)
                    "Success"
                }
            assertEquals("Success", result)
        }

    // ============================================================
    // 3. ТЕСТИРОВАНИЕ ОТМЕНЫ
    // ============================================================

    @Test
    fun `отмена корутины`() =
        runTest {
            var cancelled = false

            val job =
                launch {
                    try {
                        delay(Long.MAX_VALUE) // Бесконечное ожидание
                    } catch (e: CancellationException) {
                        cancelled = true
                        throw e // Важно перебросить CancellationException!
                    }
                }

            // Корутина запущена
            advanceUntilIdle()
            assertFalse(cancelled)

            // Отменяем
            job.cancel()
            advanceUntilIdle()

            assertTrue(cancelled)
            assertTrue(job.isCancelled)
        }

    // ============================================================
    // 4. ТЕСТИРОВАНИЕ ASYNC С ИСКЛЮЧЕНИЯМИ
    // ============================================================

    @Test
    fun `async - исключение при await`() =
        runTest {
            // Используем supervisorScope чтобы исключение не пробросилось в родительский scope
            kotlinx.coroutines.supervisorScope {
                val deferred =
                    async {
                        delay(100)
                        throw RuntimeException("Async failed")
                    }

                try {
                    deferred.await()
                    fail("Ожидалось исключение")
                } catch (e: RuntimeException) {
                    assertEquals("Async failed", e.message)
                }
            }
        }

    @Test
    fun `async - успешный результат`() =
        runTest {
            val deferred =
                async {
                    delay(100)
                    42
                }

            assertEquals(42, deferred.await())
        }

    // ============================================================
    // ВСПОМОГАТЕЛЬНЫЕ ФУНКЦИИ
    // ============================================================

    private suspend fun failingFunction(): String {
        delay(100)
        throw IllegalArgumentException("Invalid input")
    }
}
