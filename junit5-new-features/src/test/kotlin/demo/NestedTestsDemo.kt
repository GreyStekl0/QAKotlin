package demo

import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*

/**
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║           @Nested — ВЛОЖЕННЫЕ ТЕСТЫ (НОВОЕ В JUNIT 5!)                       ║
 * ╠══════════════════════════════════════════════════════════════════════════════╣
 * ║  JUnit 4: @RunWith(Enclosed.class) — неудобно, ограничено                    ║
 * ║  JUnit 5: @Nested — элегантное решение для группировки тестов                ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 *
 * Преимущества @Nested:
 * - Логическая группировка тестов
 * - Иерархическая структура отчётов
 * - Каждый вложенный класс может иметь свой @BeforeEach
 * - Наследование контекста от родителя
 */
@DisplayName("Калькулятор")
class NestedTestsDemo {
    private lateinit var calculator: Calculator

    @BeforeEach
    fun setUp() {
        calculator = Calculator()
    }

    @Nested
    @DisplayName("Операция сложения")
    inner class AdditionTests {
        @Test
        @DisplayName("1 + 1 = 2")
        fun `one plus one`() {
            assertEquals(2, calculator.add(1, 1))
        }

        @Test
        @DisplayName("Сложение с нулём")
        fun `add zero`() {
            assertEquals(5, calculator.add(5, 0))
        }

        @Test
        @DisplayName("Сложение отрицательных чисел")
        fun `add negative numbers`() {
            assertEquals(-5, calculator.add(-2, -3))
        }

        @Nested
        @DisplayName("Особые случаи сложения")
        inner class EdgeCases {
            @Test
            @DisplayName("Сложение с MAX_VALUE")
            fun `add with max value`() {
                // Переполнение
                val result = calculator.add(Int.MAX_VALUE, 1)
                assertEquals(Int.MIN_VALUE, result)
            }
        }
    }

    @Nested
    @DisplayName("Операция вычитания")
    inner class SubtractionTests {
        @Test
        @DisplayName("5 - 3 = 2")
        fun `five minus three`() {
            assertEquals(2, calculator.subtract(5, 3))
        }

        @Test
        @DisplayName("Вычитание из нуля")
        fun `subtract from zero`() {
            assertEquals(-5, calculator.subtract(0, 5))
        }
    }

    @Nested
    @DisplayName("Операция деления")
    inner class DivisionTests {
        @Test
        @DisplayName("10 / 2 = 5")
        fun `ten divided by two`() {
            assertEquals(5, calculator.divide(10, 2))
        }

        @Test
        @DisplayName("Деление на ноль выбрасывает исключение")
        fun `divide by zero throws exception`() {
            assertThrows<ArithmeticException> {
                calculator.divide(10, 0)
            }
        }

        @Nested
        @DisplayName("Деление с остатком")
        inner class DivisionWithRemainder {
            @Test
            @DisplayName("7 / 3 = 2 (целочисленное)")
            fun `integer division`() {
                assertEquals(2, calculator.divide(7, 3))
            }
        }
    }

    // Простой калькулятор для демонстрации
    class Calculator {
        fun add(
            a: Int,
            b: Int,
        ): Int = a + b

        fun subtract(
            a: Int,
            b: Int,
        ): Int = a - b

        fun divide(
            a: Int,
            b: Int,
        ): Int = a / b
    }
}

/**
 * Пример структурирования BDD-style тестов с @Nested
 */
@DisplayName("Корзина покупок")
class ShoppingCartNestedTest {
    private lateinit var cart: ShoppingCart

    @BeforeEach
    fun setUp() {
        cart = ShoppingCart()
    }

    @Nested
    @DisplayName("Когда корзина пуста")
    inner class WhenEmpty {
        @Test
        @DisplayName("Общая сумма = 0")
        fun `total is zero`() {
            assertEquals(0.0, cart.total, 0.01)
        }

        @Test
        @DisplayName("Количество товаров = 0")
        fun `item count is zero`() {
            assertEquals(0, cart.itemCount)
        }

        @Nested
        @DisplayName("После добавления товара")
        inner class AfterAddingItem {
            @BeforeEach
            fun addItem() {
                cart.addItem("Apple", 1.50)
            }

            @Test
            @DisplayName("Количество товаров = 1")
            fun `item count is one`() {
                assertEquals(1, cart.itemCount)
            }

            @Test
            @DisplayName("Общая сумма = цена товара")
            fun `total equals item price`() {
                assertEquals(1.50, cart.total, 0.01)
            }

            @Nested
            @DisplayName("После добавления ещё одного товара")
            inner class AfterAddingAnotherItem {
                @BeforeEach
                fun addAnotherItem() {
                    cart.addItem("Banana", 0.75)
                }

                @Test
                @DisplayName("Количество товаров = 2")
                fun `item count is two`() {
                    assertEquals(2, cart.itemCount)
                }

                @Test
                @DisplayName("Общая сумма = сумма цен")
                fun `total is sum of prices`() {
                    assertEquals(2.25, cart.total, 0.01)
                }
            }
        }
    }

    // Простая модель корзины
    class ShoppingCart {
        private val items = mutableListOf<Pair<String, Double>>()

        val itemCount: Int get() = items.size
        val total: Double get() = items.sumOf { it.second }

        fun addItem(
            name: String,
            price: Double,
        ) {
            items.add(name to price)
        }
    }
}
