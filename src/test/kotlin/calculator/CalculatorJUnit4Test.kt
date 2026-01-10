package calculator

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertNotSame
import junit.framework.TestCase.assertTrue
import junit.framework.TestCase.fail
import org.junit.After
import org.junit.AfterClass
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Before
import org.junit.BeforeClass
import org.junit.Ignore
import org.junit.Test

/**
 * Тесты для калькулятора, демонстрирующие возможности JUnit 4
 */
class CalculatorJUnit4Test {
    companion object {
        private lateinit var calculator: Calculator

        @BeforeClass
        @JvmStatic
        fun beforeAllTests() {
            println("@BeforeClass - выполняется ОДИН РАЗ перед всеми тестами класса\n")
            calculator = Calculator()
        }

        @AfterClass
        @JvmStatic
        fun afterAllTests() {
            println("JUnit4: @AfterClass - выполняется ОДИН РАЗ после всех тестов класса")
        }
    }

    // ===== @Before - выполняется ПЕРЕД каждым тестом =====
    @Before
    fun setUp() {
        println("🔧 JUnit4: @Before - создаем новый экземпляр Calculator")
    }

    // ===== @After - выполняется ПОСЛЕ каждого теста =====
    @After
    fun tearDown() {
        println("🧹 JUnit4: @After - тест завершен\n")
    }

    // ===== assertEquals - проверяет равенство двух значений =====
    @Test
    fun `проверка сложения двух чисел`() {
        val result = calculator.add(2, 3)
        assertEquals("2 + 3 должно быть равно 5", 5, result)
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
        assertNotEquals("10 - 4 НЕ должно быть равно 5", 5, result)
        assertEquals(6, result)
    }

    // ===== assertTrue и assertFalse - проверка boolean условий =====
    @Test
    fun `проверка положительного числа`() {
        assertTrue("5 должно быть положительным", calculator.isPositive(5))
        assertTrue(calculator.isPositive(1))
    }

    @Test
    fun `проверка отрицательного и нулевого числа`() {
        assertFalse("-5 не должно быть положительным", calculator.isPositive(-5))
        assertFalse("0 не должен быть положительным", calculator.isPositive(0))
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

        assertNull("Значение должно быть null", nullValue)
        assertNotNull("Значение НЕ должно быть null", notNullValue)
    }

    // ===== assertSame и assertNotSame - проверка ссылок на объекты =====
    @Test
    fun `проверка одинаковых ссылок`() {
        val calc1 = calculator
        val calc2 = calculator
        val calc3 = Calculator()

        assertSame("calc1 и calc2 должны ссылаться на один объект", calc1, calc2)
        assertNotSame("calc1 и calc3 должны ссылаться на разные объекты", calc1, calc3)
    }

    // ===== @Test(expected = ...) - проверка что метод выбрасывает исключение =====
    @Test(expected = IllegalArgumentException::class)
    fun `деление на ноль выбрасывает исключение`() {
        calculator.divide(10, 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `факториал отрицательного числа выбрасывает исключение`() {
        calculator.factorial(-1)
    }

    // ===== Альтернативный способ проверки исключений через try-catch =====
    @Test
    fun `проверка исключения с проверкой сообщения`() {
        try {
            calculator.divide(10, 0)
            fail("Ожидалось исключение IllegalArgumentException")
        } catch (e: IllegalArgumentException) {
            assertTrue(e.message?.contains("ноль") == true)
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

    // ===== assertArrayEquals - проверка содержимого массивов =====
    @Test
    fun `проверка содержимого массивов`() {
        val expected = arrayOf(1, 2, 3, 4, 5)
        val actual = arrayOf(1, 2, 3, 4, 5)

        assertArrayEquals("Массивы должны быть одинаковыми", expected, actual)
    }

    @Test
    fun `проверка содержимого примитивных массивов`() {
        val expected = intArrayOf(1, 2, 3, 4, 5)
        val actual = intArrayOf(1, 2, 3, 4, 5)

        assertArrayEquals(expected, actual)
    }

    // ===== @Ignore - пропуск теста =====
    @Ignore("Этот тест временно отключен")
    @Test
    fun `этот тест будет пропущен`() {
        // Этот тест не будет выполняться
        assertEquals("Этот тест помечен @Ignore и не выполнится", 1, 2)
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

    // ===== @Test(timeout = ...) - ограничение времени выполнения теста =====
    @Test(timeout = 1000) // 1 секунда
    fun `тест с ограничением времени`() {
        // Этот тест должен выполниться менее чем за 1 секунду
        val result = calculator.factorial(10)
        assertEquals(3628800L, result)
    }

    // ===== assertThat с Hamcrest (если подключен) - более выразительные проверки =====
    // Для использования assertThat с Hamcrest нужно добавить зависимость:
    // testImplementation("org.hamcrest:hamcrest:2.2")
    //
    // Пример:
    // import org.hamcrest.CoreMatchers.*
    // assertThat(calculator.add(2, 3), `is`(5))
    // assertThat(calculator.add(2, 3), not(6))

    // ===== Проверка с delta для чисел с плавающей точкой =====
    @Test
    fun `проверка чисел с плавающей точкой`() {
        val expected = 0.3
        val actual = 0.1 + 0.2
        // delta - допустимая погрешность
        assertEquals(expected, actual, 0.0001)
    }
}
