package calculator

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

/**
 * Демонстрация паттерна Arrange-Act-Assert (AAA)
 *
 * Паттерн AAA — это стандартный способ структурирования юнит-тестов,
 * который делает тесты читаемыми, понятными и легко поддерживаемыми.
 *
 * 📦 ARRANGE (Подготовка) — настройка тестовых данных и окружения
 * 🎬 ACT (Действие) — выполнение тестируемого кода
 * ✅ ASSERT (Проверка) — проверка ожидаемого результата
 */
class ArrangeActAssertDemo {
    // ═══════════════════════════════════════════════════════════════════════════
    // ПРИМЕР 1: Простейший тест с AAA
    // ═══════════════════════════════════════════════════════════════════════════
    @Test
    fun `сложение двух положительных чисел`() {
        // ═══ ARRANGE (Подготовка) ═══
        // Создаем объект калькулятора и определяем входные данные
        val calculator = Calculator()
        val firstNumber = 5
        val secondNumber = 3
        val expectedResult = 8

        // ═══ ACT (Действие) ═══
        // Выполняем тестируемую операцию
        val actualResult = calculator.add(firstNumber, secondNumber)

        // ═══ ASSERT (Проверка) ═══
        // Проверяем, что результат соответствует ожиданиям
        assertEquals(expectedResult, actualResult)
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // ПРИМЕР 2: Тест с несколькими проверками
    // ═══════════════════════════════════════════════════════════════════════════
    @Test
    fun `проверка четности числа`() {
        // ═══ ARRANGE ═══
        val calculator = Calculator()
        val evenNumber = 42
        val oddNumber = 17

        // ═══ ACT ═══
        val isEvenResult = calculator.isEven(evenNumber)
        val isOddResult = calculator.isEven(oddNumber)

        // ═══ ASSERT ═══
        assertTrue(isEvenResult, "42 должно быть четным")
        assertTrue(!isOddResult, "17 не должно быть четным")
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // ПРИМЕР 3: Тест с проверкой исключения
    // ═══════════════════════════════════════════════════════════════════════════
    @Test
    fun `деление на ноль выбрасывает исключение`() {
        // ═══ ARRANGE ═══
        val calculator = Calculator()
        val dividend = 100
        val divisor = 0

        // ═══ ACT & ASSERT ═══
        // В случае проверки исключений ACT и ASSERT объединяются
        val exception =
            assertFailsWith<IllegalArgumentException> {
                calculator.divide(dividend, divisor)
            }

        // ═══ ДОПОЛНИТЕЛЬНАЯ ПРОВЕРКА ═══
        assertTrue(exception.message?.contains("ноль") == true)
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // ПРИМЕР 4: Тест с комплексной подготовкой
    // ═══════════════════════════════════════════════════════════════════════════
    @Test
    fun `вычисление факториала большого числа`() {
        // ═══ ARRANGE ═══
        val calculator = Calculator()
        val inputNumber = 10
        // Факториал 10! = 10 × 9 × 8 × 7 × 6 × 5 × 4 × 3 × 2 × 1 = 3628800
        val expectedFactorial = 3628800L

        // ═══ ACT ═══
        val actualFactorial = calculator.factorial(inputNumber)

        // ═══ ASSERT ═══
        assertEquals(
            expected = expectedFactorial,
            actual = actualFactorial,
            message = "Факториал 10 должен равняться 3628800",
        )
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // ПРИМЕР 5: Цепочка операций
    // ═══════════════════════════════════════════════════════════════════════════
    @Test
    fun `комплексное вычисление (2 + 3) умножить на 4`() {
        // ═══ ARRANGE ═══
        val calculator = Calculator()
        val a = 2
        val b = 3
        val multiplier = 4
        val expectedResult = 20 // (2 + 3) * 4 = 20

        // ═══ ACT ═══
        val sum = calculator.add(a, b)
        val finalResult = calculator.multiply(sum, multiplier)

        // ═══ ASSERT ═══
        assertEquals(expectedResult, finalResult)
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // ПРИМЕР 6: Граничные значения (Edge Cases)
    // ═══════════════════════════════════════════════════════════════════════════
    @Test
    fun `проверка граничных значений для isPositive`() {
        // ═══ ARRANGE ═══
        val calculator = Calculator()
        val zero = 0
        val negativeOne = -1
        val positiveOne = 1

        // ═══ ACT ═══
        val zeroIsPositive = calculator.isPositive(zero)
        val negativeIsPositive = calculator.isPositive(negativeOne)
        val positiveIsPositive = calculator.isPositive(positiveOne)

        // ═══ ASSERT ═══
        assertEquals(false, zeroIsPositive, "Ноль не является положительным")
        assertEquals(false, negativeIsPositive, "-1 не является положительным")
        assertEquals(true, positiveIsPositive, "1 является положительным")
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // ANTI-PATTERN: Как НЕ надо писать тесты
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * ❌ ПЛОХОЙ ПРИМЕР - всё смешано в кучу:
     */
    @Test
    fun badTest() {
        assertEquals(5, Calculator().add(2, 3))
        assertEquals(6, Calculator().multiply(2, 3))
        assertTrue(Calculator().isPositive(5))
    }

    /**
     * Проблемы:
     * - Невозможно понять, что конкретно тестируется
     * - При падении теста непонятно, какая именно проверка упала
     * - Тест делает слишком много вещей
     */

    // ═══════════════════════════════════════════════════════════════════════════
    // BEST PRACTICE: Один тест = одно утверждение (логически)
    // ═══════════════════════════════════════════════════════════════════════════
    @Test
    fun `умножение на ноль всегда даёт ноль`() {
        // ═══ ARRANGE ═══
        val calculator = Calculator()
        val anyNumber = 999
        val zero = 0

        // ═══ ACT ═══
        val result = calculator.multiply(anyNumber, zero)

        // ═══ ASSERT ═══
        assertEquals(0, result, "Любое число, умноженное на 0, должно давать 0")
    }
}
