package org.example.classes

/**
 * Демонстрация Data Class в Kotlin
 *
 * Data class автоматически генерирует:
 * - equals() и hashCode()
 * - toString()
 * - copy()
 * - componentN() функции для деструктуризации
 */

// Обычный класс
class RegularPerson(
    val name: String,
    val age: Int,
)

// Data class - компилятор генерирует много полезных методов
data class DataPerson(
    val name: String,
    val age: Int,
)

data class User(
    val id: Long,
    val username: String,
    val email: String,
    val isActive: Boolean = true, // Значение по умолчанию
) {
    // Можно добавлять свои методы
    fun getDisplayName(): String = "@$username"

    // Свойства вне конструктора НЕ участвуют в equals/hashCode/toString
    var lastLoginTime: Long = 0
}

data class Address(
    val city: String,
    val street: String,
    val zipCode: String,
)

data class Employee(
    val id: Int,
    val name: String,
    val address: Address,
    val salary: Double,
)

fun main() {
    val regularPerson = RegularPerson("Алексей", 25)
    val dataPerson = DataPerson("Алексей", 25)

    println("Regular class: $regularPerson") // Выведет что-то вроде RegularPerson@1234abcd
    println("Data class: $dataPerson") // Выведет DataPerson(name=Алексей, age=25)

    val person1 = DataPerson("Борис", 30)
    val person2 = DataPerson("Борис", 30)
    val person3 = DataPerson("Виктор", 30)

    println("person1 == person2: ${person1 == person2}") // true - одинаковые данные
    println("person1 == person3: ${person1 == person3}") // false - разные имена

    val regular1 = RegularPerson("Борис", 30)
    val regular2 = RegularPerson("Борис", 30)
    println("regular1 == regular2: ${regular1 == regular2}") // false - сравниваются ссылки!

    println("person1.hashCode(): ${person1.hashCode()}")
    println("person2.hashCode(): ${person2.hashCode()}") // Одинаковый с person1

    val personSet = setOf(person1, person2, person3)
    println("Set size: ${personSet.size}") // 2 (person1 и person2 считаются одинаковыми)

    val original = DataPerson("Галина", 28)
    println("Original: $original")

    // Копия с изменением одного поля
    val olderPerson = original.copy(age = 29)
    println("After birthday: $olderPerson")

    // Копия с изменением нескольких полей
    val differentPerson = original.copy(name = "Дарья", age = 22)
    println("Different person: $differentPerson")

    val user = DataPerson("Евгений", 35)

    // Деструктуризация в отдельные переменные
    val (name, age) = user
    println("name = $name, age = $age")

    // Деструктуризация в цикле
    val users =
        listOf(
            DataPerson("Анна", 20),
            DataPerson("Борис", 25),
            DataPerson("Виктор", 30),
        )

    println("\nПользователи:")
    for ((userName, userAge) in users) {
        println("  $userName - $userAge лет")
    }

    val employee =
        Employee(
            id = 1,
            name = "Иван Петров",
            address = Address("Москва", "ул. Ленина, 10", "101000"),
            salary = 100000.0,
        )
    println(employee)

    // Изменение вложенного объекта через copy
    val movedEmployee =
        employee.copy(
            address = employee.address.copy(city = "Санкт-Петербург"),
        )
    println("После переезда: $movedEmployee")

    val user1 = User(1, "john", "john@example.com")
    val user2 = User(1, "john", "john@example.com")

    user1.lastLoginTime = 1000
    user2.lastLoginTime = 2000

    // lastLoginTime не участвует в equals!
    println("user1 == user2: ${user1 == user2}") // true
    println("user1: $user1") // lastLoginTime не выводится в toString
}
