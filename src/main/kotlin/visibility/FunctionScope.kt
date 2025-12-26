package org.example.visibility

/**
 * Демонстрация области видимости функций
 */

// public функция (по умолчанию) - видна везде
fun topLevelPublic() {
    println("Top-level public функция")
}

// private функция - видна только в этом файле
private fun topLevelPrivate() {
    println("Top-level private функция")
}

fun outerFunction() {
    println("=== Локальные функции ===")

    val outerVar = "Переменная внешней функции"

    // Локальная функция - видна только внутри outerFunction
    fun localFunction() {
        println("Я локальная функция")
        println("Имею доступ к: $outerVar") // ✅ Доступ к переменным внешней функции
    }

    // Ещё одна локальная функция
    fun anotherLocalFunction() {
        println("Я другая локальная функция")
        localFunction() // ✅ Можно вызывать другие локальные функции
    }

    // Вложенная локальная функция
    fun nestedOuter() {
        val nestedVar = "Переменная вложенной функции"

        fun nestedInner() {
            println("Глубоко вложенная функция")
            println("Доступ к: $outerVar") // ✅ Доступ к внешней переменной
            println("Доступ к: $nestedVar") // ✅ Доступ к переменной родительской функции
        }

        nestedInner()
    }

    localFunction()
    anotherLocalFunction()
    nestedOuter()
}

// localFunction() // ❌ Ошибка! Локальная функция не видна снаружи

class Calculator {
    // public метод (по умолчанию)
    fun add(
        a: Int,
        b: Int,
    ): Int = a + b

    // private метод - только внутри класса
    private fun validateInput(value: Int): Boolean = value >= 0

    // protected метод - в классе и наследниках
    protected fun formatResult(result: Int): String = "Результат: $result"

    // internal метод - в пределах модуля
    internal fun resetState() {
        println("Сброс состояния")
    }

    fun calculate(
        a: Int,
        b: Int,
    ): String {
        // Используем private метод внутри класса
        if (!validateInput(a) || !validateInput(b)) {
            return "Ошибка: отрицательные числа"
        }
        val result = add(a, b)
        return formatResult(result)
    }
}

// ========== ФУНКЦИИ-РАСШИРЕНИЯ ==========

// Функция-расширение для String - видна везде в этом файле (и там, где импортирована)
fun String.addExclamation(): String = "$this!"

// private функция-расширение - только в этом файле
private fun String.secretTransform(): String = this.uppercase()

fun main() {
    println("=== Область видимости функций ===\n")

    // Top-level функции
    topLevelPublic()
    topLevelPrivate() // ✅ Доступна в этом файле

    println()

    // Вызов функции с локальными функциями
    outerFunction()

    println("\n=== Методы класса ===")
    val calc = Calculator()
    println(calc.add(5, 3)) // ✅ public
    println(calc.calculate(10, 20)) // ✅ public
    calc.resetState() // ✅ internal (мы в том же модуле)
    // calc.validateInput(5)          // ❌ private - ошибка!
    // calc.formatResult(100)         // ❌ protected - ошибка!

    println("\n=== Функции-расширения ===")
    println("Привет".addExclamation())
    println("hello".secretTransform()) // ✅ Доступна в этом файле
}
