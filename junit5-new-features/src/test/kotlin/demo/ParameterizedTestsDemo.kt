package demo

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.*
import java.util.stream.Stream

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           @ParameterizedTest — ПАРАМЕТРИЗАЦИЯ В JUNIT 5                      ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 4: @RunWith(Parameterized.class) — громоздко, конструктор             ║
 * ║  JUnit 5: @ParameterizedTest + источники данных — элегантно и гибко          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@DisplayName("Параметризованные тесты JUnit 5")
class ParameterizedTestsDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. @ValueSource — ПРОСТЫЕ ЗНАЧЕНИЯ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * @ValueSource — для примитивов и строк
     * Поддерживает: ints, longs, doubles, strings, classes и т.д.
     */
    @ParameterizedTest(name = "Строка \"{0}\" не пуста")
    @ValueSource(strings = ["hello", "world", "JUnit 5"])
    @DisplayName("ValueSource со строками")
    fun `strings are not empty`(value: String) {
        assertTrue(value.isNotEmpty())
    }

    @ParameterizedTest(name = "{0} — чётное число")
    @ValueSource(ints = [2, 4, 6, 8, 100])
    @DisplayName("ValueSource с числами")
    fun `numbers are even`(number: Int) {
        assertEquals(0, number % 2)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. @NullSource, @EmptySource, @NullAndEmptySource
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * Специальные источники для null и пустых значений
     */
    @ParameterizedTest
    @NullSource
    @DisplayName("NullSource — передаёт null")
    fun `test with null`(value: String?) {
        assertNull(value)
    }

    @ParameterizedTest
    @EmptySource
    @DisplayName("EmptySource — передаёт пустую строку")
    fun `test with empty string`(value: String) {
        assertTrue(value.isEmpty())
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = ["  ", "\t", "\n"])
    @DisplayName("Проверка blank строк")
    fun `test with blank strings`(value: String?) {
        assertTrue(value.isNullOrBlank())
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. @EnumSource — ЗНАЧЕНИЯ ENUM
    // ════════════════════════════════════════════════════════════════════════════

    enum class DayOfWeek { MON, TUE, WED, THU, FRI, SAT, SUN }

    @ParameterizedTest(name = "{0} — день недели")
    @EnumSource(DayOfWeek::class)
    @DisplayName("EnumSource — все значения enum")
    fun `all days of week`(day: DayOfWeek) {
        assertNotNull(day)
    }

    @ParameterizedTest(name = "{0} — выходной")
    @EnumSource(value = DayOfWeek::class, names = ["SAT", "SUN"])
    @DisplayName("EnumSource — только выбранные значения")
    fun `weekend days only`(day: DayOfWeek) {
        assertTrue(day == DayOfWeek.SAT || day == DayOfWeek.SUN)
    }

    @ParameterizedTest(name = "{0} — будний день")
    @EnumSource(value = DayOfWeek::class, mode = EnumSource.Mode.EXCLUDE, names = ["SAT", "SUN"])
    @DisplayName("EnumSource — исключение значений")
    fun `weekdays only`(day: DayOfWeek) {
        assertTrue(day != DayOfWeek.SAT && day != DayOfWeek.SUN)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. @CsvSource — CSV ДАННЫЕ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * @CsvSource — несколько параметров в CSV формате
     * Гораздо удобнее, чем конструктор в JUnit 4!
     */
    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource(
        "1, 1, 2",
        "2, 3, 5",
        "10, -5, 5",
        "0, 0, 0",
    )
    @DisplayName("CsvSource — сложение")
    fun `addition test`(
        a: Int,
        b: Int,
        expected: Int,
    ) {
        assertEquals(expected, a + b)
    }

    @ParameterizedTest(name = "'{0}'.length = {1}")
    @CsvSource(
        "hello, 5",
        "JUnit, 5",
        "'', 0", // Пустая строка
        "' ', 1", // Пробел
    )
    @DisplayName("CsvSource со строками")
    fun `string length test`(
        input: String,
        expectedLength: Int,
    ) {
        assertEquals(expectedLength, input.length)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 5. @CsvFileSource — ДАННЫЕ ИЗ CSV ФАЙЛА
    // ════════════════════════════════════════════════════════════════════════════

    // Создайте файл: src/test/resources/test-data.csv
    // firstName,lastName,age
    // John,Doe,30
    // Jane,Smith,25

    // @ParameterizedTest
    // @CsvFileSource(resources = ["/test-data.csv"], numLinesToSkip = 1)
    // fun `test from CSV file`(firstName: String, lastName: String, age: Int) {
    //     assertTrue(firstName.isNotEmpty())
    //     assertTrue(age > 0)
    // }

    // ════════════════════════════════════════════════════════════════════════════
    // 6. @MethodSource — ДАННЫЕ ИЗ МЕТОДА
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * @MethodSource — данные из статического метода
     * Самый гибкий способ, позволяет генерировать сложные объекты
     */
    @ParameterizedTest(name = "{0}² = {1}")
    @MethodSource("squareTestData")
    @DisplayName("MethodSource — квадраты чисел")
    fun `square test`(
        input: Int,
        expected: Int,
    ) {
        assertEquals(expected, input * input)
    }

    companion object {
        @JvmStatic
        fun squareTestData(): Stream<Arguments> =
            Stream.of(
                Arguments.of(1, 1),
                Arguments.of(2, 4),
                Arguments.of(3, 9),
                Arguments.of(-2, 4),
                Arguments.of(0, 0),
            )

        @JvmStatic
        fun emailTestData(): List<Arguments> =
            listOf(
                Arguments.of("user@example.com", true),
                Arguments.of("invalid-email", false),
                Arguments.of("user@domain", false),
                Arguments.of("user.name+tag@example.com", true),
            )
    }

    @ParameterizedTest(name = "isValidEmail(\"{0}\") = {1}")
    @MethodSource("emailTestData")
    @DisplayName("MethodSource — валидация email")
    fun `email validation`(
        email: String,
        expected: Boolean,
    ) {
        val isValid = email.contains("@") && email.contains(".")
        assertEquals(expected, isValid)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 7. @ArgumentsSource — КАСТОМНЫЙ ПРОВАЙДЕР
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * @ArgumentsSource — для переиспользуемых провайдеров данных
     */
    class FibonacciArgumentsProvider : ArgumentsProvider {
        override fun provideArguments(context: org.junit.jupiter.api.extension.ExtensionContext): Stream<Arguments> =
            Stream.of(
                Arguments.of(0, 0),
                Arguments.of(1, 1),
                Arguments.of(2, 1),
                Arguments.of(3, 2),
                Arguments.of(4, 3),
                Arguments.of(5, 5),
                Arguments.of(6, 8),
            )
    }

    @ParameterizedTest(name = "fib({0}) = {1}")
    @ArgumentsSource(FibonacciArgumentsProvider::class)
    @DisplayName("ArgumentsSource — числа Фибоначчи")
    fun `fibonacci test`(
        n: Int,
        expected: Int,
    ) {
        assertEquals(expected, fibonacci(n))
    }

    private fun fibonacci(n: Int): Int =
        when (n) {
            0 -> 0
            1 -> 1
            else -> fibonacci(n - 1) + fibonacci(n - 2)
        }
}
