package calculator

import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Ignore
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNotSame
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue
import kotlin.test.expect
import kotlin.test.fail

/**
 * Тесты для калькулятора, демонстрирующие возможности kotlin test
 */
class CalculatorTest {
    private lateinit var calculator: Calculator

    // ===== @BeforeTest - выполняется ПЕРЕД каждым тестом =====
    @BeforeTest
    fun setUp() {
        println("🔧 Подготовка: создаем новый экземпляр Calculator")
        calculator = Calculator()
    }

    // ===== @AfterTest - выполняется ПОСЛЕ каждого теста =====
    @AfterTest
    fun tearDown() {
        println("🧹 Очистка: тест завершен\n")
    }

    // ===== assertEquals - проверяет равенство двух значений =====
    @Test
    fun `проверка сложения двух чисел`() {
        val result = calculator.add(2, 3)
        assertEquals(5, result, "2 + 3 должно быть равно 5")
    }

    @Test
    fun `проверка сложения отрицательных чисел`() {
        assertEquals(-5, calculator.add(-2, -3))
        assertEquals(0, calculator.add(-5, 5))
    }

    // ===== assertNotEquals - проверяет НЕравенство двух значений =====
    @Test
    fun `проверка вычитания`() {
        val result = calculator.subtract(10, 4)
        assertNotEquals(5, result, "10 - 4 НЕ должно быть равно 5")
        assertEquals(6, result)
    }

    // ===== assertTrue и assertFalse - проверка boolean условий =====
    @Test
    fun `проверка положительного числа`() {
        assertTrue(calculator.isPositive(5), "5 должно быть положительным")
        assertTrue(calculator.isPositive(1))
    }

    @Test
    fun `проверка отрицательного и нулевого числа`() {
        assertFalse(calculator.isPositive(-5), "-5 не должно быть положительным")
        assertFalse(calculator.isPositive(0), "0 не должен быть положительным")
    }

    // ===== Проверка четности =====
    @Test
    fun `проверка четных чисел`() {
        assertTrue(calculator.isEven(4))
        assertTrue(calculator.isEven(0))
        assertTrue(calculator.isEven(-2))
    }

    @Test
    fun `проверка нечетных чисел`() {
        assertFalse(calculator.isEven(3))
        assertFalse(calculator.isEven(-1))
    }

    // ===== assertNull и assertNotNull - проверка на null =====
    @Test
    fun `проверка на null`() {
        val nullValue: String? = null
        val notNullValue: String? = "Hello"

        assertNull(nullValue, "Значение должно быть null")
        assertNotNull(notNullValue, "Значение НЕ должно быть null")
    }

    // ===== assertSame и assertNotSame - проверка ссылок на объекты =====
    @Test
    fun `проверка одинаковых ссылок`() {
        val calc1 = calculator
        val calc2 = calculator
        val calc3 = Calculator()

        assertSame(calc1, calc2, "calc1 и calc2 должны ссылаться на один объект")
        assertNotSame(calc1, calc3, "calc1 и calc3 должны ссылаться на разные объекты")
    }

    // ===== assertFailsWith - проверка, что метод выбрасывает исключение =====
    @Test
    fun `деление на ноль выбрасывает исключение`() {
        val exception =
            assertFailsWith<IllegalArgumentException> {
                calculator.divide(10, 0)
            }
        // Можно также проверить сообщение исключения
        assertTrue(exception.message?.contains("ноль") == true)
    }

    @Test
    fun `факториал отрицательного числа выбрасывает исключение`() {
        assertFailsWith<IllegalArgumentException>(
            message = "Ожидаем IllegalArgumentException для отрицательного числа",
        ) {
            calculator.factorial(-1)
        }
    }

    // ===== Обычные тесты для проверки логики =====
    @Test
    fun `проверка умножения`() {
        assertEquals(15, calculator.multiply(3, 5))
        assertEquals(0, calculator.multiply(0, 100))
        assertEquals(-12, calculator.multiply(-3, 4))
    }

    @Test
    fun `проверка деления`() {
        assertEquals(5, calculator.divide(10, 2))
        assertEquals(0, calculator.divide(0, 5))
        assertEquals(-3, calculator.divide(-9, 3))
    }

    @Test
    fun `проверка факториала`() {
        assertEquals(1L, calculator.factorial(0))
        assertEquals(1L, calculator.factorial(1))
        assertEquals(120L, calculator.factorial(5))
        assertEquals(3628800L, calculator.factorial(10))
    }

    // ===== assertContentEquals - проверка содержимого коллекций =====
    @Test
    fun `проверка содержимого списков`() {
        val expected = listOf(1, 2, 3, 4, 5)
        val actual = listOf(1, 2, 3, 4, 5)
        val wrongOrder = listOf(5, 4, 3, 2, 1)

        assertContentEquals(expected, actual, "Списки должны быть одинаковыми")
        assertContentEquals(expected.toTypedArray(), actual.toTypedArray())
    }

    // ===== assertContains - проверка, что элемент содержится в коллекции =====
    @Test
    fun `проверка наличия элемента в коллекции`() {
        val numbers = listOf(1, 2, 3, 4, 5)
        assertContains(numbers, 3, "Список должен содержать 3")
    }

    @Test
    fun `проверка наличия подстроки в строке`() {
        val text = "Hello, Kotlin Test!"
        assertContains(text, "Kotlin")
        assertContains(text, "Test")
    }

    // ===== @Ignore - пропуск теста =====
    @Ignore
    @Test
    fun `этот тест будет пропущен`() {
        // Этот тест не будет выполняться
        assertEquals(1, 2, "Этот тест помечен @Ignore и не выполнится")
    }

    // ===== fail() - принудительный провал теста =====
    @Test
    fun `демонстрация условного fail`() {
        val value = 10
        if (value < 0) {
            fail("Значение не должно быть отрицательным")
        }
        assertTrue(value >= 0)
    }

    // ===== expect - установка ожидаемого значения =====
    @Test
    fun `использование expect для проверки`() {
        expect(6) { calculator.multiply(2, 3) }
        expect(10) { calculator.add(7, 3) }
    }
}
