package org.example.classes

/**
 * Демонстрация Companion Object в Kotlin
 *
 * Companion object - это объект, связанный с классом (аналог static в Java)
 * Позволяет создавать "статические" методы и свойства
 */

class Counter {
    // Обычное свойство - у каждого экземпляра своё значение
    var instanceCount = 0

    companion object {
        // Свойство companion object - общее для всех экземпляров
        var totalCount = 0

        // Метод companion object - вызывается без создания экземпляра
        fun printTotal() {
            println("Общий счётчик: $totalCount")
        }
    }

    fun increment() {
        instanceCount++
        totalCount++ // Доступ к companion object из экземпляра
    }
}

class Logger {
    companion object Factory {
        fun create(name: String): Logger {
            println("Создан логгер: $name")
            return Logger()
        }
    }

    fun log(message: String) {
        println("[LOG] $message")
    }
}

class MathUtils {
    companion object {
        const val PI = 3.14159
        const val E = 2.71828

        fun square(x: Double) = x * x

        fun cube(x: Double) = x * x * x
    }
}

class Account private constructor(
    val name: String,
    val role: String,
) {
    companion object {
        // Фабричные методы для создания разных типов аккаунтов
        fun createAdmin(name: String) = Account(name, "ADMIN")

        fun createGuest() = Account("Гость", "GUEST")

        fun createRegular(name: String) = Account(name, "USER")
    }

    override fun toString() = "Account(name=$name, role=$role)"
}

fun main() {
    println("=== Companion Object ===\n")

    // Вызов без создания экземпляра
    Counter.printTotal()
    println("Total: ${Counter.totalCount}")

    val counter1 = Counter()
    val counter2 = Counter()

    counter1.increment()
    counter1.increment()
    counter2.increment()

    println("counter1.instanceCount = ${counter1.instanceCount}") // 2
    println("counter2.instanceCount = ${counter2.instanceCount}") // 1
    println("Counter.totalCount = ${Counter.totalCount}") // 3 (общий)

    val logger = Logger.create("main") // Обычный вызов
    val logger2 = Logger.Factory.create("db") // Вызов по имени
    logger.log("Hello!")

    println("PI = ${MathUtils.PI}")
    println("5² = ${MathUtils.square(5.0)}")
    println("3³ = ${MathUtils.cube(3.0)}")

    val admin = Account.createAdmin("Алексей")
    val guest = Account.createGuest()
    val user = Account.createRegular("Борис")

    println(admin)
    println(guest)
    println(user)
}
