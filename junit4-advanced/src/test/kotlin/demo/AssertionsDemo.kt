package demo

import org.hamcrest.CoreMatchers.*
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers
import org.junit.Assert.*
import org.junit.Test

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║              ASSERTIONS — МЕТОДЫ ПРОВЕРОК                                    ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  Стандартные Assert.* и Hamcrest matchers                                    ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */
class AssertionsDemo {
    // ════════════════════════════════════════════════════════════════════════════
    // 1. БАЗОВЫЕ ASSERTIONS
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    fun `assertEquals - проверка равенства`() {
        assertEquals(4, 2 + 2)
        assertEquals("hello", "hello")
        assertEquals(3.14, 3.14159, 0.01) // С погрешностью для double

        // С сообщением об ошибке
        assertEquals("Сумма должна быть 4", 4, 2 + 2)
    }

    @Test
    fun `assertTrue и assertFalse`() {
        assertTrue(5 > 3)
        assertTrue("Должно быть true", "hello".startsWith("he"))

        assertFalse(5 < 3)
        assertFalse("Должно быть false", "hello".isEmpty())
    }

    @Test
    fun `assertNull и assertNotNull`() {
        val nullValue: String? = null
        val nonNullValue: String? = "value"

        assertNull(nullValue)
        assertNotNull(nonNullValue)
        assertNotNull("Не должно быть null", nonNullValue)
    }

    @Test
    fun `assertSame и assertNotSame - проверка ссылок`() {
        val list1 = listOf(1, 2, 3)
        val list2 = list1 // Та же ссылка
        val list3 = listOf(1, 2, 3) // Другой объект

        assertSame(list1, list2) // Одна и та же ссылка
        assertNotSame(list1, list3) // Разные объекты
        assertEquals(list1, list3) // Но равны по содержимому
    }

    @Test
    fun `assertArrayEquals - сравнение массивов`() {
        val expected = intArrayOf(1, 2, 3)
        val actual = intArrayOf(1, 2, 3)

        assertArrayEquals(expected, actual)
        assertArrayEquals(arrayOf("a", "b"), arrayOf("a", "b"))
    }

    @Test(expected = AssertionError::class)
    fun `fail - явный провал теста`() {
        if (true) {
            fail("Этот код не должен выполняться")
        }
    }

    // ════════════════════════════════════════════════════════════════════════════
    // 2. HAMCREST MATCHERS — ЧИТАЕМЫЕ ПРОВЕРКИ
    // ════════════════════════════════════════════════════════════════════════════

    @Test
    fun `assertThat с базовыми matchers`() {
        // Более читаемый синтаксис
        assertThat(2 + 2, `is`(4))
        assertThat("hello", `is`(equalTo("hello")))
        assertThat("hello", `is`(not(equalTo("world"))))
    }

    @Test
    fun `assertThat - проверка null`() {
        val nullValue: String? = null
        val nonNullValue: String? = "value"

        assertThat(nullValue, `is`(nullValue()))
        assertThat(nonNullValue, `is`(notNullValue()))
    }

    @Test
    fun `assertThat - проверка строк`() {
        val text = "Hello, World!"

        assertThat(text, startsWith("Hello"))
        assertThat(text, endsWith("!"))
        assertThat(text, containsString("World"))
        assertThat(text.lowercase(), containsString("world"))
    }

    @Test
    fun `assertThat - проверка типов`() {
        val obj: Any = "hello"

        assertThat(obj, instanceOf(String::class.java))
        assertThat(obj, `is`(instanceOf(CharSequence::class.java)))
    }

    @Test
    fun `assertThat - комбинирование matchers`() {
        val value = 15

        // allOf — все условия должны выполниться (AND)
        assertThat(
            value,
            allOf(
                Matchers.greaterThan(10),
                Matchers.lessThan(20),
            ),
        )

        // anyOf — хотя бы одно условие (OR)
        assertThat(
            value,
            anyOf(
                `is`(10),
                `is`(15),
                `is`(20),
            ),
        )
    }

    @Test
    fun `assertThat - проверка коллекций`() {
        val list = listOf(1, 2, 3, 4, 5)

        assertThat(list, hasItem(3))
        assertThat(list, hasItems(1, 3, 5))
        assertThat(list, Matchers.hasSize(5))
        assertThat(list, Matchers.contains(1, 2, 3, 4, 5)) // Точный порядок
        assertThat(list, Matchers.containsInAnyOrder(5, 4, 3, 2, 1)) // Любой порядок
    }

    @Test
    fun `assertThat - проверка Map`() {
        val map = mapOf("a" to 1, "b" to 2, "c" to 3)

        assertThat(map, Matchers.hasKey("a"))
        assertThat(map, Matchers.hasValue(2))
        assertThat(map, Matchers.hasEntry("c", 3))
        assertThat(map, Matchers.aMapWithSize(3))
    }

    @Test
    fun `assertThat - числовые matchers`() {
        val value = 42

        assertThat(value, Matchers.greaterThan(40))
        assertThat(value, Matchers.greaterThanOrEqualTo(42))
        assertThat(value, Matchers.lessThan(50))
        assertThat(value, Matchers.lessThanOrEqualTo(42))

        // Для double с погрешностью
        assertThat(3.14159, Matchers.closeTo(3.14, 0.01))
    }

    @Test
    fun `assertThat - кастомное сообщение`() {
        val result = calculate()

        assertThat(
            "Результат вычисления должен быть положительным",
            result,
            Matchers.greaterThan(0),
        )
    }

    private fun calculate(): Int = 42
}
