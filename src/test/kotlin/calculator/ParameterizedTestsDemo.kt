package calculator

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

/**
 * ╔═══════════════════════════════════════════════════════════════════════════╗
 * ║                    PARAMETERIZED TESTS в JUnit 4                          ║
 * ╚═══════════════════════════════════════════════════════════════════════════╝
 *
 * Параметризованные тесты позволяют запускать один и тот же тест
 * с разными наборами данных. Это избавляет от дублирования кода.
 *
 * ┌─────────────────────────────────────────────────────────────────────────────┐
 * │ Без параметризации:              │ С параметризацией:                      │
 * ├─────────────────────────────────────────────────────────────────────────────┤
 * │ @Test fun add_2_3() { ... }      │ @Test fun add() {                       │
 * │ @Test fun add_5_7() { ... }      │   // выполнится для всех пар данных     │
 * │ @Test fun add_0_0() { ... }      │ }                                       │
 * │ @Test fun add_neg() { ... }      │                                         │
 * └─────────────────────────────────────────────────────────────────────────────┘
 */

// ═══════════════════════════════════════════════════════════════════════════
// СПОСОБ 1: Классический Parameterized Runner (через конструктор)
// ═══════════════════════════════════════════════════════════════════════════

/**
 * @RunWith(Parameterized::class) — указывает JUnit использовать
 * специальный runner для параметризованных тестов.
 *
 * Данные передаются через КОНСТРУКТОР класса.
 */
@RunWith(Parameterized::class)
class AdditionParameterizedTest(
    private val a: Int, // первый параметр
    private val b: Int, // второй параметр
    private val expected: Int, // ожидаемый результат
    private val description: String, // описание теста (для читаемости)
) {
    companion object {
        /**
         * @JvmStatic — обязательно для Kotlin!
         * @Parameterized.Parameters — метод, возвращающий тестовые данные
         *
         * name = "..." — шаблон имени теста в отчёте:
         *   {index} — порядковый номер
         *   {0}, {1}, {2}, {3} — параметры по индексу
         */
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: {3} → {0} + {1} = {2}")
        fun data(): Collection<Array<Any>> =
            listOf(
                // ┌─────┬─────┬──────────┬─────────────────────────────┐
                // │  a  │  b  │ expected │        description          │
                // └─────┴─────┴──────────┴─────────────────────────────┘
                arrayOf(2, 3, 5, "сложение положительных"),
                arrayOf(0, 0, 0, "сложение нулей"),
                arrayOf(-2, -3, -5, "сложение отрицательных"),
                arrayOf(-5, 5, 0, "сложение противоположных"),
                arrayOf(100, 200, 300, "сложение больших чисел"),
                arrayOf(Int.MAX_VALUE - 1, 1, Int.MAX_VALUE, "граничное значение"),
            )
    }

    private val calculator = Calculator()

    @Test
    fun `проверка сложения`() {
        // Этот тест выполнится 6 раз — для каждого набора данных
        val result = calculator.add(a, b)
        assertEquals("$description: $a + $b должно равняться $expected", expected, result)
    }
}

// ═══════════════════════════════════════════════════════════════════════════
// СПОСОБ 2: Parameterized с несколькими тестами
// ═══════════════════════════════════════════════════════════════════════════

@RunWith(Parameterized::class)
class MultiplicationParameterizedTest(
    private val a: Int,
    private val b: Int,
    private val expectedProduct: Int,
    private val expectedIsEvenA: Boolean,
) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: a={0}, b={1}")
        fun data(): Collection<Array<Any>> =
            listOf(
                arrayOf(2, 3, 6, true),
                arrayOf(4, 5, 20, true),
                arrayOf(7, 8, 56, false),
                arrayOf(0, 100, 0, true),
                arrayOf(-3, 4, -12, false),
            )
    }

    private val calculator = Calculator()

    @Test
    fun `проверка умножения`() {
        assertEquals(expectedProduct, calculator.multiply(a, b))
    }

    @Test
    fun `проверка четности первого числа`() {
        assertEquals(expectedIsEvenA, calculator.isEven(a))
    }
}

// ═══════════════════════════════════════════════════════════════════════════
// СПОСОБ 3: Проверка исключений с параметрами
// ═══════════════════════════════════════════════════════════════════════════

@RunWith(Parameterized::class)
class DivisionByZeroParameterizedTest(
    private val dividend: Int,
    private val description: String,
) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: {1}")
        fun data(): Collection<Array<Any>> =
            listOf(
                arrayOf(1, "деление 1 на 0"),
                arrayOf(100, "деление 100 на 0"),
                arrayOf(-50, "деление -50 на 0"),
                arrayOf(0, "деление 0 на 0"),
                arrayOf(Int.MAX_VALUE, "деление MAX_VALUE на 0"),
            )
    }

    private val calculator = Calculator()

    @Test(expected = IllegalArgumentException::class)
    fun `деление на ноль всегда выбрасывает исключение`() {
        calculator.divide(dividend, 0)
    }
}

// ═══════════════════════════════════════════════════════════════════════════
// СПОСОБ 4: Проверка граничных значений (Boundary Testing)
// ═══════════════════════════════════════════════════════════════════════════

@RunWith(Parameterized::class)
class IsPositiveParameterizedTest(
    private val number: Int,
    private val expected: Boolean,
    private val description: String,
) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: {2}")
        fun data(): Collection<Array<Any>> =
            listOf(
                // Граничные значения
                arrayOf(0, false, "ноль — не положительное"),
                arrayOf(1, true, "единица — положительное"),
                arrayOf(-1, false, "минус единица — не положительное"),
                // Экстремальные значения
                arrayOf(Int.MAX_VALUE, true, "MAX_VALUE — положительное"),
                arrayOf(Int.MIN_VALUE, false, "MIN_VALUE — не положительное"),
                // Обычные значения
                arrayOf(42, true, "42 — положительное"),
                arrayOf(-100, false, "-100 — не положительное"),
            )
    }

    private val calculator = Calculator()

    @Test
    fun `проверка isPositive`() {
        assertEquals(description, expected, calculator.isPositive(number))
    }
}

// ═══════════════════════════════════════════════════════════════════════════
// СПОСОБ 5: Факториал с проверкой нескольких значений
// ═══════════════════════════════════════════════════════════════════════════

@RunWith(Parameterized::class)
class FactorialParameterizedTest(
    private val n: Int,
    private val expected: Long,
) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: {0}! = {1}")
        fun data(): Collection<Array<Any>> =
            listOf(
                arrayOf(0, 1L),
                arrayOf(1, 1L),
                arrayOf(2, 2L),
                arrayOf(3, 6L),
                arrayOf(4, 24L),
                arrayOf(5, 120L),
                arrayOf(6, 720L),
                arrayOf(7, 5040L),
                arrayOf(8, 40320L),
                arrayOf(9, 362880L),
                arrayOf(10, 3628800L),
            )
    }

    private val calculator = Calculator()

    @Test
    fun `проверка факториала`() {
        assertEquals("$n! должен равняться $expected", expected, calculator.factorial(n))
    }
}

// ═══════════════════════════════════════════════════════════════════════════
// АЛЬТЕРНАТИВА: Псевдо-параметризация в обычном тесте (без Runner)
// ═══════════════════════════════════════════════════════════════════════════

/**
 * Если не хотите использовать @RunWith(Parameterized::class),
 * можно сделать "ручную" параметризацию через цикл.
 *
 * ⚠️ МИНУС: При падении теста непонятно, на каком именно наборе данных он упал.
 */
class ManualParameterizedTest {
    private val calculator = Calculator()

    @Test
    fun `проверка сложения — ручная параметризация`() {
        val testCases =
            listOf(
                Triple(2, 3, 5),
                Triple(0, 0, 0),
                Triple(-2, -3, -5),
                Triple(-5, 5, 0),
            )

        testCases.forEach { (a, b, expected) ->
            assertEquals(
                "$a + $b должно равняться $expected",
                expected,
                calculator.add(a, b),
            )
        }
    }
}
