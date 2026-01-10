package calculator

/**
 * Простой калькулятор для демонстрации kotlin test
 */
class Calculator {
    fun add(
        a: Int,
        b: Int,
    ): Int = a + b

    fun subtract(
        a: Int,
        b: Int,
    ): Int = a - b

    fun multiply(
        a: Int,
        b: Int,
    ): Int = a * b

    fun divide(
        a: Int,
        b: Int,
    ): Int {
        require(b != 0) { "Деление на ноль невозможно" }
        return a / b
    }

    fun isPositive(number: Int): Boolean = number > 0

    fun isEven(number: Int): Boolean = number % 2 == 0

    fun factorial(n: Int): Long {
        require(n >= 0) { "Факториал отрицательного числа не определен" }
        return if (n <= 1) 1L else n * factorial(n - 1)
    }
}
