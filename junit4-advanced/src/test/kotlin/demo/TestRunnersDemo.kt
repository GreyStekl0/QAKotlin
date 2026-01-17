package demo

import org.junit.*
import org.junit.Assert.*
import org.junit.experimental.categories.Categories
import org.junit.experimental.categories.Categories.IncludeCategory
import org.junit.experimental.categories.Category
import org.junit.runner.RunWith
import org.junit.runners.Suite

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║              TEST RUNNERS — РАННЕРЫ И СЬЮТЫ                                  ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  @RunWith — позволяет использовать кастомные раннеры                         ║
 * ║  Suite — объединение тестов в группы                                         ║
 * ║  Categories — категоризация тестов                                           ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

// ════════════════════════════════════════════════════════════════════════════
// 1. TEST SUITE — ОБЪЕДИНЕНИЕ ТЕСТОВ
// ════════════════════════════════════════════════════════════════════════════

/**
 * @Suite — объединяет несколько тестовых классов в один запуск.
 */
@RunWith(Suite::class)
@Suite.SuiteClasses(
    FastTests::class,
    SlowTests::class,
)
class AllTestsSuite
// Этот класс остаётся пустым — он только объединяет тесты

// ════════════════════════════════════════════════════════════════════════════
// 2. CATEGORIES — КАТЕГОРИЗАЦИЯ ТЕСТОВ
// ════════════════════════════════════════════════════════════════════════════

/**
 * Интерфейсы-маркеры для категорий.
 */
interface FastTest // Быстрые тесты (unit)

interface SlowTest // Медленные тесты (integration)

interface DatabaseTest // Тесты с БД

interface NetworkTest // Тесты с сетью

/**
 * Тесты с категориями.
 */
class FastTests {
    @Test
    @Category(FastTest::class)
    fun `быстрый unit тест 1`() {
        assertTrue(1 + 1 == 2)
    }

    @Test
    @Category(FastTest::class)
    fun `быстрый unit тест 2`() {
        assertEquals("hello", "hello")
    }
}

class SlowTests {
    @Test
    @Category(SlowTest::class, DatabaseTest::class)
    fun `медленный тест с БД`() {
        Thread.sleep(10)
        assertTrue(true)
    }

    @Test
    @Category(SlowTest::class, NetworkTest::class)
    fun `медленный тест с сетью`() {
        Thread.sleep(10)
        assertTrue(true)
    }
}

/**
 * Suite, который запускает только тесты категории FastTest.
 */
@RunWith(Categories::class)
@IncludeCategory(FastTest::class)
@Suite.SuiteClasses(
    FastTests::class,
    SlowTests::class,
)
class FastTestsSuite
// Запустит только тесты с @Category(FastTest::class)

/**
 * Suite, который запускает только тесты категории SlowTest.
 */
@RunWith(Categories::class)
@IncludeCategory(SlowTest::class)
@Suite.SuiteClasses(
    FastTests::class,
    SlowTests::class,
)
class SlowTestsSuite
// Запустит только тесты с @Category(SlowTest::class)

// ════════════════════════════════════════════════════════════════════════════
// 3. @FixMethodOrder — ПОРЯДОК ВЫПОЛНЕНИЯ ТЕСТОВ
// ════════════════════════════════════════════════════════════════════════════

/**
 * @FixMethodOrder — задаёт порядок выполнения тестов.
 *
 * Варианты:
 * - NAME_ASCENDING — по алфавиту
 * - JVM — порядок JVM (недетерминированный)
 * - DEFAULT — порядок по умолчанию
 */
@org.junit.FixMethodOrder(org.junit.runners.MethodSorters.NAME_ASCENDING)
class OrderedTestsDemo {
    companion object {
        val executionOrder = mutableListOf<String>()

        @AfterClass
        @JvmStatic
        fun verifyOrder() {
            println("Execution order: $executionOrder")
            assertEquals(listOf("a_first", "b_second", "c_third"), executionOrder)
        }
    }

    @Test
    fun c_third() {
        executionOrder.add("c_third")
    }

    @Test
    fun a_first() {
        executionOrder.add("a_first")
    }

    @Test
    fun b_second() {
        executionOrder.add("b_second")
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 4. ENCLOSED RUNNER — ВЛОЖЕННЫЕ ТЕСТОВЫЕ КЛАССЫ
// ════════════════════════════════════════════════════════════════════════════

/**
 * @Enclosed — позволяет группировать тесты во вложенные классы.
 * Полезно для организации тестов по функциональности.
 */
@RunWith(org.junit.experimental.runners.Enclosed::class)
class CalculatorTests {
    class AdditionTests {
        @Test
        fun `1 + 1 = 2`() = assertEquals(2, 1 + 1)

        @Test
        fun `0 + 0 = 0`() = assertEquals(0, 0 + 0)

        @Test
        fun `-1 + 1 = 0`() = assertEquals(0, -1 + 1)
    }

    class SubtractionTests {
        @Test
        fun `5 - 3 = 2`() = assertEquals(2, 5 - 3)

        @Test
        fun `0 - 0 = 0`() = assertEquals(0, 0 - 0)
    }

    class MultiplicationTests {
        @Test
        fun `2 x 3 = 6`() = assertEquals(6, 2 * 3)

        @Test
        fun `0 x 100 = 0`() = assertEquals(0, 0 * 100)
    }
}
