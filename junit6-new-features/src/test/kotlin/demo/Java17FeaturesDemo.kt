package demo

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           JAVA 17+ BASELINE (НОВОЕ В JUNIT 6!)                               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 5: Java 8+                                                            ║
 * ║  JUnit 6: Java 17+ (BREAKING CHANGE!)                                        ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 *
 * Почему Java 17?
 * 1. Java 17 — LTS версия, широко принята в индустрии
 * 2. Spring Framework 6, Spring Boot 3 требуют Java 17+
 * 3. Позволяет использовать современные фичи языка в JUnit:
 *    - Records
 *    - Sealed classes
 *    - Pattern matching
 *    - Text blocks
 *    - Switch expressions
 *
 * Для проектов на Java 8-16: JUnit 5 будет поддерживаться ещё минимум год.
 */
@DisplayName("Java 17+ baseline в JUnit 6")
class Java17FeaturesDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. RECORDS В ТЕСТАХ
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * Java Records (Java 16+) — теперь могут использоваться в JUnit API
     */
    @JvmRecord
    data class Person(
        val name: String,
        val age: Int,
    )

    @Test
    @DisplayName("Records в тестах")
    fun `records in tests`() {
        val person = Person("Alice", 30)

        assertEquals("Alice", person.name)
        assertEquals(30, person.age)

        // Records отлично подходят для test data classes
        val testData =
            listOf(
                Person("Alice", 30),
                Person("Bob", 25),
                Person("Charlie", 35),
            )

        assertTrue(testData.all { it.age > 0 })
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. SEALED CLASSES
    // ════════════════════════════════════════════════════════════════════════════

    /**
     * Sealed classes (Java 17) — exhaustive when/switch
     */
    sealed interface Result {
        @JvmRecord data class Success(
            val value: String,
        ) : Result

        @JvmRecord data class Error(
            val message: String,
        ) : Result

        data object Loading : Result
    }

    @Test
    @DisplayName("Sealed classes в тестах")
    fun `sealed classes in tests`() {
        val result: Result = Result.Success("data")

        // Exhaustive when (Kotlin)
        val message =
            when (result) {
                is Result.Success -> "Got: ${result.value}"
                is Result.Error -> "Error: ${result.message}"
                is Result.Loading -> "Loading..."
            }

        assertEquals("Got: data", message)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 3. TEXT BLOCKS
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Text blocks для JSON/XML в тестах")
    fun `text blocks for test data`() {
        // Text blocks (Java 15+) — удобно для JSON в тестах
        val expectedJson =
            """
            {
                "name": "Alice",
                "age": 30,
                "active": true
            }
            """.trimIndent()

        assertTrue(expectedJson.contains("Alice"))
        assertTrue(expectedJson.contains("age"))
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 4. PATTERN MATCHING
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Pattern matching в assertions")
    fun `pattern matching in tests`() {
        val obj: Any = "Hello, World!"

        // Pattern matching for instanceof (Java 16+)
        // В Kotlin это smart cast
        if (obj is String) {
            assertTrue(obj.startsWith("Hello"))
        }
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 5. SWITCH EXPRESSIONS
    // ════════════════════════════════════════════════════════════════════════════

    enum class Status { PENDING, APPROVED, REJECTED }

    @Test
    @DisplayName("Switch expressions")
    fun `switch expressions in tests`() {
        val status = Status.APPROVED

        // Switch expression (Java 14+) — в Kotlin это when
        val result =
            when (status) {
                Status.PENDING -> "Waiting"
                Status.APPROVED -> "Done"
                Status.REJECTED -> "Failed"
            }

        assertEquals("Done", result)
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 6. НОВЫЕ API JAVA 17
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("Новые API Java 17+ доступны в тестах")
    fun `java 17 apis available`() {
        // Stream.toList() (Java 16+)
        val list = listOf(1, 2, 3).stream().toList()
        assertEquals(listOf(1, 2, 3), list)

        // String methods
        val text = "  hello  "
        assertEquals("hello", text.trim())
        assertTrue("".isBlank())
    }
}
