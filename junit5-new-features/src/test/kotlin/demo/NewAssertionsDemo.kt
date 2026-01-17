package demo

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.assertTimeout
import org.junit.jupiter.api.assertTimeoutPreemptively
import java.time.Duration

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           НОВЫЕ ASSERTIONS В JUNIT 5                                         ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 4: Assert.assertEquals(), @Test(expected = ...)                       ║
 * ║  JUnit 5: Assertions.* + assertAll, assertThrows, assertTimeout              ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@DisplayName("Новые Assertions в JUnit 5")
class NewAssertionsDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. assertThrows — ПРОВЕРКА ИСКЛЮЧЕНИЙ С LAMBDA
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: @Test(expected = ...) или try-catch
     * JUnit 5: assertThrows {} — возвращает исключение для проверки
     */
    @Test
    @DisplayName("assertThrows — проверка типа исключения")
    fun `assertThrows returns exception`() {
        val exception =
            assertThrows<IllegalArgumentException> {
                throw IllegalArgumentException("Invalid value")
            }

        // Можем проверить сообщение!
        assertEquals("Invalid value", exception.message)
        assertTrue(exception.message!!.contains("Invalid"))
    }

    @Test
    @DisplayName("assertThrows — деление на ноль")
    fun `division by zero throws ArithmeticException`() {
        val exception =
            assertThrows<ArithmeticException> {
                @Suppress("DIVISION_BY_ZERO")
                val result = 1 / 0
                println(result)
            }
        assertNotNull(exception)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. assertDoesNotThrow — ПРОВЕРКА ОТСУТСТВИЯ ИСКЛЮЧЕНИЯ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: нет аналога
     * JUnit 5: assertDoesNotThrow {} — явная проверка что исключения нет
     */
    @Test
    @DisplayName("assertDoesNotThrow — код не выбрасывает исключение")
    fun `code does not throw`() {
        val result =
            assertDoesNotThrow {
                "hello".uppercase()
            }
        assertEquals("HELLO", result)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. assertAll — ГРУППИРОВКА ASSERTIONS
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: первый упавший assert останавливает тест
     * JUnit 5: assertAll {} — выполняет ВСЕ проверки и показывает ВСЕ ошибки
     *
     * Преимущество: видим полную картину проблем, а не только первую ошибку
     */
    @Test
    @DisplayName("assertAll — все проверки выполняются")
    fun `assertAll executes all assertions`() {
        val person = Person("John", "Doe", 30)

        assertAll(
            "person properties",
            { assertEquals("John", person.firstName) },
            { assertEquals("Doe", person.lastName) },
            { assertTrue(person.age > 0) },
            { assertTrue(person.age < 150) },
        )
    }

    @Test
    @DisplayName("assertAll — группировка по категориям")
    fun `assertAll with grouped assertions`() {
        val address = Address("Main St", "New York", "10001")

        assertAll(
            "Address validation",
            { assertNotNull(address.street, "Street should not be null") },
            { assertNotNull(address.city, "City should not be null") },
            { assertTrue(address.zipCode.length == 5, "ZIP should be 5 digits") },
        )
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. assertTimeout — ПРОВЕРКА ВРЕМЕНИ ВЫПОЛНЕНИЯ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: @Test(timeout = ...) или @Rule
     * JUnit 5: assertTimeout {} — более гибкий, возвращает результат
     */
    @Test
    @DisplayName("assertTimeout — код выполняется вовремя")
    fun `assertTimeout checks execution time`() {
        val result =
            assertTimeout(Duration.ofSeconds(1)) {
                Thread.sleep(100)
                "completed"
            }
        assertEquals("completed", result)
    }

    /**
     * assertTimeoutPreemptively — прерывает выполнение при превышении таймаута
     * (assertTimeout ждёт завершения)
     */
    @Test
    @DisplayName("assertTimeoutPreemptively — прерывает при таймауте")
    fun `assertTimeoutPreemptively interrupts`() {
        assertTimeoutPreemptively(Duration.ofMillis(500)) {
            Thread.sleep(100)
            "fast operation"
        }
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 5. СООБЩЕНИЯ КАК LAMBDA (ЛЕНИВОЕ ВЫЧИСЛЕНИЕ)
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * JUnit 4: сообщение всегда вычисляется
     * JUnit 5: сообщение как lambda — вычисляется только при ошибке
     */
    @Test
    @DisplayName("Ленивое вычисление сообщений")
    fun `lazy message evaluation`() {
        val value = 42

        // Сообщение вычисляется только если assert упал
        assertTrue(value > 0) { "Value $value should be positive (expensive computation: ${expensiveComputation()})" }
    }

    private fun expensiveComputation(): String {
        println("Expensive computation called!")
        return "result"
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 6. assertIterableEquals, assertLinesMatch — СРАВНЕНИЕ КОЛЛЕКЦИЙ
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("assertIterableEquals — сравнение коллекций")
    fun `assertIterableEquals compares collections`() {
        val expected = listOf(1, 2, 3)
        val actual = listOf(1, 2, 3)

        assertIterableEquals(expected, actual)
    }

    @Test
    @DisplayName("assertLinesMatch — сравнение строк с regex")
    fun `assertLinesMatch supports regex`() {
        val expected =
            listOf(
                "First line",
                ">> skip >>", // Специальный маркер — пропустить строки
                "\\d+ items found", // Regex паттерн
                "Last line",
            )
        val actual =
            listOf(
                "First line",
                "Some skipped content",
                "Another skipped line",
                "42 items found",
                "Last line",
            )

        assertLinesMatch(expected, actual)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 7. assertArrayEquals ДЛЯ ВЛОЖЕННЫХ МАССИВОВ
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("assertArrayEquals — многомерные массивы")
    fun `assertArrayEquals with nested arrays`() {
        val expected = arrayOf(intArrayOf(1, 2), intArrayOf(3, 4))
        val actual = arrayOf(intArrayOf(1, 2), intArrayOf(3, 4))

        assertArrayEquals(expected, actual)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // ВСПОМОГАТЕЛЬНЫЕ КЛАССЫ
    // ════════════════════════════════════════════════════════════════════════════

    data class Person(
        val firstName: String,
        val lastName: String,
        val age: Int,
    )

    data class Address(
        val street: String,
        val city: String,
        val zipCode: String,
    )
}
