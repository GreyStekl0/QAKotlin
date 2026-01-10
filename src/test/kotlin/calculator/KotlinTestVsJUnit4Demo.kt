package calculator

import org.junit.After
import org.junit.AfterClass
import org.junit.Assert.assertArrayEquals
import org.junit.Before
import org.junit.BeforeClass
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.assertContains
import kotlin.test.assertContentEquals
import kotlin.test.assertFailsWith
import kotlin.test.expect
import kotlin.test.Test as KotlinTest
import kotlin.test.assertEquals as ktAssertEquals
import kotlin.test.assertTrue as ktAssertTrue
import org.junit.Assert.assertEquals as junitAssertEquals
import org.junit.Assert.assertTrue as junitAssertTrue
import org.junit.Assert.fail as junitFail
import org.junit.Test as JUnit4Test

/**
 * ╔═══════════════════════════════════════════════════════════════════════════╗
 * ║                         KOTLIN TEST vs JUNIT 4                            ║
 * ╠═══════════════════════════════════════════════════════════════════════════╣
 * ║                                                                           ║
 * ║  Kotlin Test — это мультиплатформенная библиотека тестирования,          ║
 * ║  которая может работать поверх JUnit 4, JUnit 5 или TestNG.              ║
 * ║                                                                           ║
 * ║  JUnit 4 — классический Java-фреймворк для тестирования.                 ║
 * ║                                                                           ║
 * ╚═══════════════════════════════════════════════════════════════════════════╝
 *
 * ОСНОВНЫЕ РАЗЛИЧИЯ:
 *
 * ┌─────────────────────────────────────────────────────────────────────────────┐
 * │ Функция              │ Kotlin Test              │ JUnit 4                   │
 * ├─────────────────────────────────────────────────────────────────────────────┤
 * │ Аннотация теста      │ @Test                    │ @Test                     │
 * │ Перед каждым тестом  │ @BeforeTest              │ @Before                   │
 * │ После каждого теста  │ @AfterTest               │ @After                    │
 * │ Перед всеми тестами  │ ❌ Нет                   │ @BeforeClass              │
 * │ После всех тестов    │ ❌ Нет                   │ @AfterClass               │
 * │ Проверка исключений  │ assertFailsWith<T> {}    │ @Test(expected = T::class)│
 * │ Порядок аргументов   │ (expected, actual)       │ (expected, actual)        │
 * │ Сообщение об ошибке  │ Последний аргумент       │ Первый аргумент           │
 * │ Таймаут теста        │ ❌ Нет                   │ @Test(timeout = ms)       │
 * │ Проверка коллекций   │ assertContains           │ ❌ Нет (нужен Hamcrest)   │
 * │ Проверка содержимого │ assertContentEquals      │ assertArrayEquals         │
 * │ expect {}            │ ✅ Есть                  │ ❌ Нет                    │
 * └─────────────────────────────────────────────────────────────────────────────┘
 */

// ╔═══════════════════════════════════════════════════════════════════════════╗
// ║                    ПРИМЕРЫ С KOTLIN TEST                                  ║
// ╚═══════════════════════════════════════════════════════════════════════════╝

class KotlinTestExamples {
    private lateinit var calculator: Calculator

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 LIFECYCLE: @BeforeTest / @AfterTest
    // В Kotlin Test НЕТ аналога @BeforeClass/@AfterClass
    // ───────────────────────────────────────────────────────────────────────────
    @BeforeTest
    fun setUp() {
        println("📦 Kotlin Test: @BeforeTest - перед каждым тестом")
        calculator = Calculator()
    }

    @AfterTest
    fun tearDown() {
        println("🧹 Kotlin Test: @AfterTest - после каждого теста\n")
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ПОРЯДОК АРГУМЕНТОВ: assertEquals(expected, actual, message?)
    // Сообщение — ПОСЛЕДНИЙ аргумент (опционально)
    // ───────────────────────────────────────────────────────────────────────────
    @KotlinTest
    fun `Kotlin Test assertEquals - сообщение последним аргументом`() {
        val result = calculator.add(2, 3)

        // ✅ Kotlin Test: assertEquals(expected, actual, message?)
        ktAssertEquals(5, result, "2 + 3 должно равняться 5")
        //              ↑     ↑         ↑
        //          expected actual   message (опционально, последний)
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ПРОВЕРКА ИСКЛЮЧЕНИЙ: assertFailsWith<T> { }
    // Более элегантный и типобезопасный способ
    // ───────────────────────────────────────────────────────────────────────────
    @KotlinTest
    fun `Kotlin Test assertFailsWith - типобезопасная проверка исключений`() {
        // ✅ Kotlin Test: assertFailsWith<ExceptionType> { code }
        val exception =
            assertFailsWith<IllegalArgumentException> {
                calculator.divide(10, 0)
            }

        // Можно сразу работать с исключением!
        ktAssertTrue(exception.message?.contains("ноль") == true)
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ПРОВЕРКА КОЛЛЕКЦИЙ: assertContains, assertContentEquals
    // Удобные методы, которых нет в JUnit 4
    // ───────────────────────────────────────────────────────────────────────────
    @KotlinTest
    fun `Kotlin Test assertContains - проверка наличия элемента`() {
        val numbers = listOf(1, 2, 3, 4, 5)
        val text = "Hello Kotlin"

        // ✅ Проверка наличия элемента в коллекции
        assertContains(numbers, 3)

        // ✅ Проверка наличия подстроки в строке
        assertContains(text, "Kotlin")
    }

    @KotlinTest
    fun `Kotlin Test assertContentEquals - сравнение содержимого`() {
        val expected = listOf(1, 2, 3)
        val actual = listOf(1, 2, 3)

        // ✅ Работает с Iterable и Array
        assertContentEquals(expected, actual)
        assertContentEquals(expected.toTypedArray(), actual.toTypedArray())
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 EXPECT: функциональный стиль проверки
    // Уникальная функция Kotlin Test
    // ───────────────────────────────────────────────────────────────────────────
    @KotlinTest
    fun `Kotlin Test expect - функциональный стиль`() {
        // ✅ Более выразительный синтаксис
        expect(5) { calculator.add(2, 3) }
        expect(6) { calculator.multiply(2, 3) }
        expect(true) { calculator.isPositive(42) }
    }
}

// ╔═══════════════════════════════════════════════════════════════════════════╗
// ║                      ПРИМЕРЫ С JUNIT 4                                    ║
// ╚═══════════════════════════════════════════════════════════════════════════╝

class JUnit4Examples {
    companion object {
        private lateinit var sharedCalculator: Calculator

        // ───────────────────────────────────────────────────────────────────────
        // 📌 LIFECYCLE: @BeforeClass / @AfterClass
        // JUnit 4 поддерживает выполнение кода ОДИН РАЗ для всего класса
        // ───────────────────────────────────────────────────────────────────────
        @BeforeClass
        @JvmStatic
        fun setUpClass() {
            println("🏁 JUnit4: @BeforeClass - ОДИН РАЗ перед всеми тестами")
            sharedCalculator = Calculator()
        }

        @AfterClass
        @JvmStatic
        fun tearDownClass() {
            println("🏁 JUnit4: @AfterClass - ОДИН РАЗ после всех тестов")
        }
    }

    private lateinit var calculator: Calculator

    @Before
    fun setUp() {
        println("📦 JUnit4: @Before - перед каждым тестом")
        calculator = Calculator()
    }

    @After
    fun tearDown() {
        println("🧹 JUnit4: @After - после каждого теста\n")
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ПОРЯДОК АРГУМЕНТОВ: assertEquals(message?, expected, actual)
    // Сообщение — ПЕРВЫЙ аргумент (опционально)
    // ───────────────────────────────────────────────────────────────────────────
    @JUnit4Test
    fun `JUnit4 assertEquals - сообщение первым аргументом`() {
        val result = calculator.add(2, 3)

        // ✅ JUnit 4: assertEquals(message?, expected, actual)
        junitAssertEquals("2 + 3 должно равняться 5", 5, result)
        //                      ↑                    ↑     ↑
        //               message (опционально)   expected actual
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ПРОВЕРКА ИСКЛЮЧЕНИЙ: @Test(expected = Exception::class)
    // Декларативный способ через аннотацию
    // ───────────────────────────────────────────────────────────────────────────
    @JUnit4Test(expected = IllegalArgumentException::class)
    fun `JUnit4 expected - проверка исключений через аннотацию`() {
        // ⚠️ JUnit 4: нельзя проверить сообщение исключения таким способом
        calculator.divide(10, 0)
    }

    @JUnit4Test
    fun `JUnit4 try-catch - альтернативный способ проверки исключений`() {
        // ⚠️ Если нужно проверить сообщение — используем try-catch
        try {
            calculator.divide(10, 0)
            junitFail("Ожидалось исключение IllegalArgumentException")
        } catch (e: IllegalArgumentException) {
            junitAssertTrue(
                "Сообщение должно содержать 'ноль'",
                e.message?.contains("ноль") == true,
            )
        }
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ТАЙМАУТ: @Test(timeout = milliseconds)
    // Уникальная функция JUnit 4
    // ───────────────────────────────────────────────────────────────────────────
    @JUnit4Test(timeout = 1000)
    fun `JUnit4 timeout - ограничение времени выполнения`() {
        // ✅ Тест упадёт, если выполняется дольше 1 секунды
        val result = calculator.factorial(10)
        junitAssertEquals(3628800L, result)
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ПРОВЕРКА МАССИВОВ: assertArrayEquals
    // ───────────────────────────────────────────────────────────────────────────
    @JUnit4Test
    fun `JUnit4 assertArrayEquals - сравнение массивов`() {
        val expected = arrayOf(1, 2, 3)
        val actual = arrayOf(1, 2, 3)

        // ✅ Работает только с массивами, не с коллекциями!
        assertArrayEquals(expected, actual)

        // Для примитивных массивов
        assertArrayEquals(intArrayOf(1, 2, 3), intArrayOf(1, 2, 3))
    }

    // ───────────────────────────────────────────────────────────────────────────
    // 📌 ЧИСЛА С ПЛАВАЮЩЕЙ ТОЧКОЙ: assertEquals с delta
    // ───────────────────────────────────────────────────────────────────────────
    @JUnit4Test
    fun `JUnit4 assertEquals с delta для float и double`() {
        val expected = 0.3
        val actual = 0.1 + 0.2

        // ✅ JUnit 4: можно указать допустимую погрешность (delta)
        junitAssertEquals(expected, actual, 0.0001)
        //                   ↑         ↑       ↑
        //               expected   actual   delta (погрешность)
    }
}
