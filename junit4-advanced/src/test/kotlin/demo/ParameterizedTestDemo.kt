package demo

import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import org.junit.runners.Parameterized.Parameters

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║              @RunWith(Parameterized) — ПАРАМЕТРИЗОВАННЫЕ ТЕСТЫ               ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Позволяет запускать один тест с разными наборами данных.                    ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
@RunWith(Parameterized::class)
class ParameterizedTestDemo(
    private val input: Int,
    private val expected: Int,
    private val description: String,
) {
    companion object {
        /**
         * @Parameters — метод, возвращающий коллекцию параметров.
         * Каждый элемент — массив аргументов для конструктора.
         *
         * name = "..." — шаблон имени теста:
         *   {index} — номер набора данных
         *   {0}, {1}, {2} — значения параметров
         */
        @Parameters(name = "{index}: {2} => square({0}) = {1}")
        @JvmStatic
        fun data(): Collection<Array<Any>> =
            listOf(
                arrayOf(0, 0, "ноль"),
                arrayOf(1, 1, "единица"),
                arrayOf(2, 4, "двойка"),
                arrayOf(3, 9, "тройка"),
                arrayOf(-2, 4, "отрицательное"),
                arrayOf(10, 100, "десять"),
            )
    }

    private fun square(n: Int): Int = n * n

    @Test
    fun `проверка квадрата числа`() {
        assertEquals("$description: square($input)", expected, square(input))
    }
}

/**
 * Пример параметризованного теста для валидации email.
 */
@RunWith(Parameterized::class)
class EmailValidationParameterizedTest(
    private val email: String,
    private val isValid: Boolean,
) {
    companion object {
        @Parameters(name = "{index}: isValidEmail(\"{0}\") = {1}")
        @JvmStatic
        fun data(): Collection<Array<Any>> =
            listOf(
                // Валидные email
                arrayOf("user@example.com", true),
                arrayOf("user.name@example.com", true),
                arrayOf("user+tag@example.com", true),
                arrayOf("user@subdomain.example.com", true),
                // Невалидные email
                arrayOf("", false),
                arrayOf("userexample.com", false),
                arrayOf("user@", false),
                arrayOf("@example.com", false),
                arrayOf("user @example.com", false),
            )
    }

    private fun isValidEmail(email: String): Boolean {
        val regex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return email.matches(regex)
    }

    @Test
    fun `валидация email`() {
        assertEquals("Email: $email", isValid, isValidEmail(email))
    }
}

/**
 * Параметризованный тест с использованием Enum.
 */
@RunWith(Parameterized::class)
class HttpStatusParameterizedTest(
    private val code: Int,
    private val category: String,
) {
    companion object {
        @Parameters(name = "HTTP {0} is {1}")
        @JvmStatic
        fun data(): Collection<Array<Any>> =
            listOf(
                arrayOf(200, "Success"),
                arrayOf(201, "Success"),
                arrayOf(204, "Success"),
                arrayOf(301, "Redirect"),
                arrayOf(302, "Redirect"),
                arrayOf(400, "Client Error"),
                arrayOf(401, "Client Error"),
                arrayOf(404, "Client Error"),
                arrayOf(500, "Server Error"),
                arrayOf(503, "Server Error"),
            )
    }

    private fun categorize(code: Int): String =
        when (code) {
            in 200..299 -> "Success"
            in 300..399 -> "Redirect"
            in 400..499 -> "Client Error"
            in 500..599 -> "Server Error"
            else -> "Unknown"
        }

    @Test
    fun `категоризация HTTP статус кодов`() {
        assertEquals(category, categorize(code))
    }
}
