package demo

import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DynamicContainer.dynamicContainer
import org.junit.jupiter.api.DynamicTest.dynamicTest
import java.util.stream.Stream

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           @TestFactory — ДИНАМИЧЕСКИЕ ТЕСТЫ (НОВОЕ В JUNIT 5!)               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 4: нет аналога                                                        ║
 * ║  JUnit 5: @TestFactory — генерация тестов в runtime                          ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 *
 * Отличия от @ParameterizedTest:
 * - Тесты создаются динамически в runtime
 * - Можно генерировать тесты на основе внешних данных (файлы, БД)
 * - Поддерживает иерархию (DynamicContainer)
 * - Не поддерживает lifecycle callbacks (@BeforeEach и т.д.)
 */
@DisplayName("Динамические тесты с @TestFactory")
class DynamicTestsDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. БАЗОВЫЙ @TestFactory — КОЛЛЕКЦИЯ ТЕСТОВ
    // ════════════════════════════════════════════════════════════════════════════

    @TestFactory
    @DisplayName("Коллекция динамических тестов")
    fun `dynamic tests from collection`(): Collection<DynamicTest> =
        listOf(
            dynamicTest("Первый динамический тест") { assertTrue(true) },
            dynamicTest("Второй динамический тест") { assertEquals(4, 2 + 2) },
            dynamicTest("Третий динамический тест") { assertNotNull("hello") },
        )

    // ════════════════════════════════════════════════════════════════════════════
    // 2. @TestFactory СО STREAM
    // ════════════════════════════════════════════════════════════════════════════

    @TestFactory
    @DisplayName("Динамические тесты из Stream")
    fun `dynamic tests from stream`(): Stream<DynamicTest> =
        Stream
            .of("apple", "banana", "cherry")
            .map { fruit ->
                dynamicTest("Проверка фрукта: $fruit") {
                    assertTrue(fruit.isNotEmpty())
                    assertTrue(fruit.length > 3)
                }
            }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. ГЕНЕРАЦИЯ НА ОСНОВЕ ДАННЫХ
    // ════════════════════════════════════════════════════════════════════════════

    @TestFactory
    @DisplayName("Тесты из Map данных")
    fun `dynamic tests from map`(): Collection<DynamicTest> {
        val testData =
            mapOf(
                "hello" to 5,
                "world" to 5,
                "JUnit" to 5,
                "" to 0,
                "a" to 1,
            )

        return testData.map { (input, expectedLength) ->
            dynamicTest("\"$input\".length == $expectedLength") {
                assertEquals(expectedLength, input.length)
            }
        }
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. DynamicContainer — ИЕРАРХИЯ ТЕСТОВ
    // ════════════════════════════════════════════════════════════════════════════

    @TestFactory
    @DisplayName("Иерархия динамических тестов")
    fun `dynamic tests with containers`(): Collection<DynamicNode> =
        listOf(
            dynamicContainer(
                "Математические операции",
                listOf(
                    dynamicTest("1 + 1 = 2") { assertEquals(2, 1 + 1) },
                    dynamicTest("2 * 3 = 6") { assertEquals(6, 2 * 3) },
                    dynamicContainer(
                        "Деление",
                        listOf(
                            dynamicTest("10 / 2 = 5") { assertEquals(5, 10 / 2) },
                            dynamicTest("9 / 3 = 3") { assertEquals(3, 9 / 3) },
                        ),
                    ),
                ),
            ),
            dynamicContainer(
                "Строковые операции",
                listOf(
                    dynamicTest("uppercase") { assertEquals("HELLO", "hello".uppercase()) },
                    dynamicTest("trim") { assertEquals("hello", "  hello  ".trim()) },
                ),
            ),
        )

    // ════════════════════════════════════════════════════════════════════════════
    // 5. ГЕНЕРАЦИЯ ИЗ ВНЕШНИХ ДАННЫХ
    // ════════════════════════════════════════════════════════════════════════════

    @TestFactory
    @DisplayName("Тесты на основе конфигурации")
    fun `dynamic tests from configuration`(): Stream<DynamicTest> {
        // Имитация загрузки из файла/БД
        val testCases = loadTestCases()

        return testCases.stream().map { testCase ->
            dynamicTest(testCase.name) {
                val result = calculate(testCase.input)
                assertEquals(testCase.expected, result, testCase.description)
            }
        }
    }

    data class TestCase(
        val name: String,
        val input: Int,
        val expected: Int,
        val description: String,
    )

    private fun loadTestCases(): List<TestCase> {
        // В реальности — загрузка из файла/БД
        return listOf(
            TestCase("Квадрат 2", 2, 4, "2² должно быть 4"),
            TestCase("Квадрат 3", 3, 9, "3² должно быть 9"),
            TestCase("Квадрат 0", 0, 0, "0² должно быть 0"),
            TestCase("Квадрат -2", -2, 4, "(-2)² должно быть 4"),
        )
    }

    private fun calculate(input: Int): Int = input * input

    // ════════════════════════════════════════════════════════════════════════════
    // 6. ИТЕРАТОР И ITERABLE
    // ════════════════════════════════════════════════════════════════════════════

    @TestFactory
    @DisplayName("Тесты из Iterable")
    fun `dynamic tests from iterable`(): Iterable<DynamicTest> =
        (1..5).map { n ->
            dynamicTest("$n — положительное число") {
                assertTrue(n > 0)
            }
        }

    // ════════════════════════════════════════════════════════════════════════════
    // 7. ПРИМЕР: ТЕСТИРОВАНИЕ API ENDPOINTS
    // ════════════════════════════════════════════════════════════════════════════

    @TestFactory
    @DisplayName("Тестирование API endpoints")
    fun `api endpoint tests`(): Stream<DynamicNode> {
        val endpoints =
            listOf(
                Endpoint("/api/users", "GET", 200),
                Endpoint("/api/users/1", "GET", 200),
                Endpoint("/api/users", "POST", 201),
                Endpoint("/api/nonexistent", "GET", 404),
            )

        return endpoints.stream().map { endpoint ->
            dynamicTest("${endpoint.method} ${endpoint.path} → ${endpoint.expectedStatus}") {
                // Имитация HTTP запроса
                val actualStatus = simulateRequest(endpoint.method, endpoint.path)
                assertEquals(endpoint.expectedStatus, actualStatus)
            }
        }
    }

    data class Endpoint(
        val path: String,
        val method: String,
        val expectedStatus: Int,
    )

    private fun simulateRequest(
        method: String,
        path: String,
    ): Int =
        when {
            path.contains("nonexistent") -> 404
            method == "POST" -> 201
            else -> 200
        }
}
