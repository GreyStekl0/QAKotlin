package demo

import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import java.time.Duration

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           НОВЫЕ АННОТАЦИИ В JUNIT 5                                          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
class NewAnnotationsDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. @DisplayName — ЧЕЛОВЕКО-ЧИТАЕМЫЕ ИМЕНА
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: имя теста = имя метода (test_something_works)
     * JUnit 5: @DisplayName позволяет задать красивое имя с пробелами, emoji и т.д.
     */
    @Test
    @DisplayName("✅ Проверка сложения двух чисел")
    fun additionTest() {
        assertEquals(4, 2 + 2)
    }

    @Test
    @DisplayName("🔥 Тест с emoji в названии")
    fun emojiTest() {
        assertTrue(true)
    }

    @Test
    @DisplayName("Пользователь может войти в систему с корректными данными")
    fun userLoginTest() {
        // Читаемое описание бизнес-сценария
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. @Disabled — ЗАМЕНА @Ignore
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: @Ignore("причина")
     * JUnit 5: @Disabled("причина") — более явное название
     */
    @Test
    @Disabled("Ожидаем исправления бага JIRA-456")
    @DisplayName("Этот тест временно отключен")
    fun disabledTest() {
        fail<Unit>("Не должен выполняться")
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. @RepeatedTest — ПОВТОРЕНИЕ ТЕСТА (НОВОЕ!)
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: нет аналога (нужен @Rule или цикл)
     * JUnit 5: @RepeatedTest(n) — запускает тест n раз
     *
     * Полезно для:
     * - Проверки стабильности (flaky tests)
     * - Тестов со случайными данными
     * - Нагрузочного тестирования
     */
    @RepeatedTest(value = 3, name = "Повторение {currentRepetition} из {totalRepetitions}")
    @DisplayName("Повторяющийся тест")
    fun repeatedTest(repetitionInfo: RepetitionInfo) {
        println("Итерация ${repetitionInfo.currentRepetition} из ${repetitionInfo.totalRepetitions}")
        assertTrue(true)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. @Timeout — ТАЙМАУТ НА УРОВНЕ АННОТАЦИИ (НОВОЕ!)
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: @Test(timeout = 1000) или @Rule Timeout
     * JUnit 5: @Timeout(value, unit) — отдельная аннотация, более гибкая
     */
    @Test
    @Timeout(1) // 1 секунда по умолчанию
    @DisplayName("Тест с таймаутом 1 секунда")
    fun timeoutTest() {
        Thread.sleep(100) // Укладываемся в 1 секунду
    }

    @Test
    @Timeout(value = 500, unit = java.util.concurrent.TimeUnit.MILLISECONDS)
    @DisplayName("Тест с таймаутом 500мс")
    fun timeoutMillisTest() {
        Thread.sleep(100)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 5. LIFECYCLE — @BeforeEach/@AfterEach вместо @Before/@After
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: @Before, @After, @BeforeClass, @AfterClass
     * JUnit 5: @BeforeEach, @AfterEach, @BeforeAll, @AfterAll
     *
     * Преимущество: более понятные имена (Each = каждый, All = все)
     */
    @BeforeEach
    fun setUp() {
        println("[@BeforeEach] Выполняется перед КАЖДЫМ тестом")
    }

    @AfterEach
    fun tearDown() {
        println("[@AfterEach] Выполняется после КАЖДОГО теста")
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun setUpAll() {
            println("\n[@BeforeAll] Выполняется ОДИН РАЗ перед всеми тестами")
        }

        @AfterAll
        @JvmStatic
        fun tearDownAll() {
            println("[@AfterAll] Выполняется ОДИН РАЗ после всех тестов\n")
        }
    }

    @Test
    @DisplayName("Демонстрация lifecycle")
    fun lifecycleDemo() {
        println("[@Test] Тест выполняется")
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 6. @TestInstance — КОНТРОЛЬ LIFECYCLE ЭКЗЕМПЛЯРА (НОВОЕ!)
// ════════════════════════════════════════════════════════════════════════════

/**
 * JUnit 4: всегда новый экземпляр класса для каждого теста
 * JUnit 5: @TestInstance позволяет переиспользовать экземпляр
 *
 * PER_METHOD (default) — новый экземпляр для каждого теста (как JUnit 4)
 * PER_CLASS — один экземпляр для всех тестов класса
 *
 * С PER_CLASS:
 * - @BeforeAll/@AfterAll не требуют static
 * - Можно хранить состояние между тестами (осторожно!)
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@DisplayName("Демонстрация @TestInstance(PER_CLASS)")
class TestInstanceDemo {
    private var counter = 0

    @BeforeAll // Не нужен static!
    fun setUpAll() {
        println("[@BeforeAll] Без static благодаря PER_CLASS")
    }

    @Test
    @DisplayName("Первый тест увеличивает counter")
    fun test1() {
        counter++
        println("Counter после test1: $counter")
    }

    @Test
    @DisplayName("Второй тест видит измененный counter")
    fun test2() {
        counter++
        println("Counter после test2: $counter")
        // ВНИМАНИЕ: порядок тестов не гарантирован!
    }
}
