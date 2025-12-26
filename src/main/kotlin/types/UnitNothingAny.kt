package org.example.types

/**
 * Демонстрация специальных типов: Unit, Nothing, Any
 *
 * Any - корень иерархии типов
 * Unit - тип для функций, не возвращающих значение (аналог void)
 * Nothing - тип, который никогда не возвращает значение
 */

/**
 * Any - базовый тип для всех non-null типов в Kotlin
 * Любой объект является наследником Any
 */

fun demonstrateAny() {
    // Any может хранить значение любого типа
    val anyInt: Any = 42
    val anyString: Any = "Hello"
    val anyList: Any = listOf(1, 2, 3)

    println("anyInt: $anyInt (тип: ${anyInt::class.simpleName})")
    println("anyString: $anyString (тип: ${anyString::class.simpleName})")
    println("anyList: $anyList (тип: ${anyList::class.simpleName})")

    // Any содержит базовые методы
    println("\nМетоды Any:")
    println("anyInt.toString() = $anyInt")
    println("anyInt.hashCode() = ${anyInt.hashCode()}")
    println("anyInt.equals(42) = ${anyInt.equals(42)}")

    // Any? - может быть null
    val anyNullable: Any? = null
    println("\nanyNullable: $anyNullable")

    // Функция, принимающая Any
    fun printAnything(value: Any) {
        println("Значение: $value")
    }

    printAnything(123)
    printAnything("Текст")
    printAnything(true)
}

/**
 * Unit - тип для функций, которые не возвращают полезное значение
 * Аналог void, но Unit - это настоящий тип с единственным значением
 */

// Функция с явным указанием Unit
fun greet(name: String) {
    println("Привет, $name!")
}

// Unit можно опустить (по умолчанию)
fun greet2(name: String) {
    println("Привет, $name!")
}

// Unit можно вернуть явно
fun explicitUnit() {
    println("Выполняем что-то...")
    return Unit
}

fun demonstrateUnit() {
    // Unit - это объект-синглтон
    val unit: Unit = Unit
    println("Unit: $unit")
    println("Unit::class: ${Unit::class.simpleName}")

    // Вызов функции, возвращающей Unit
    val result = greet("Алексей")
    println("Результат greet(): $result")

    // Unit полезен в обобщённых типах
    // Например, когда нужен тип, но значение не важно

    // Список функций, которые ничего не возвращают
    val actions: List<() -> Unit> =
        listOf(
            { println("Действие 1") },
            { println("Действие 2") },
            { println("Действие 3") },
        )

    println("\nВыполнение списка действий:")
    actions.forEach { action -> action() }
}

/**
 * Nothing - тип, который никогда не возвращает значение,
 * используется для:
 * 1. Функций, которые всегда выбрасывают исключение
 * 2. Бесконечных циклов
 * 3. Как нижний тип в иерархии типов
 */

// Функция, которая всегда выбрасывает исключение
fun fail(message: String): Nothing = throw IllegalStateException(message)

// Бесконечный цикл
fun infiniteLoop(): Nothing {
    while (true) {
        // Никогда не завершится
    }
}

// TODO функция из стандартной библиотеки тоже возвращает Nothing
fun notImplemented(): Nothing = TODO("Реализовать позже")

fun demonstrateNothing() {
    println("\n=== Nothing ===\n")

    // Nothing полезен с элвис оператором
    fun getName(name: String?): String = name ?: fail("Имя не может быть null")

    println("getName(\"Алексей\"): ${getName("Алексей")}")
    // getName(null)  // Выбросит исключение

    // Nothing - подтип всех типов
    // Поэтому функция fail() может использоваться везде
    val result: String = if (true) "OK" else fail("Ошибка")
    println("result: $result")

    // Nothing? - может быть только null
    val nothing: Nothing? = null
    println("Nothing? = $nothing")

    // Пример с when
    fun process(value: Int): String =
        when {
            value > 0 -> "Положительное"
            value < 0 -> "Отрицательное"
            else -> fail("Ноль не поддерживается") // Nothing позволяет это
        }

    println("process(5): ${process(5)}")
    println("process(-3): ${process(-3)}")
}

fun main() {
    demonstrateAny()
    demonstrateUnit()
    demonstrateNothing()
}
