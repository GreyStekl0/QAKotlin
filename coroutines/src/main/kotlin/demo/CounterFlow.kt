package demo

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Примеры Flow для демонстрации тестирования.
 */
object CounterFlow {
    /**
     * Flow, который эмитит числа от 1 до count с задержкой.
     */
    fun countTo(
        count: Int,
        delayMs: Long = 100,
    ): Flow<Int> =
        flow {
            for (i in 1..count) {
                delay(delayMs)
                emit(i)
            }
        }

    /**
     * Flow, который эмитит числа, пока не встретит условие остановки.
     */
    fun countUntil(predicate: (Int) -> Boolean): Flow<Int> =
        flow {
            var i = 1
            while (!predicate(i)) {
                emit(i)
                i++
                delay(50)
            }
        }

    /**
     * Flow, который может выбросить исключение.
     */
    fun countWithError(failAt: Int): Flow<Int> =
        flow {
            for (i in 1..10) {
                if (i == failAt) {
                    throw IllegalStateException("Error at $failAt")
                }
                emit(i)
                delay(50)
            }
        }
}
