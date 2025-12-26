package org.example.collections

/**
 * Демонстрация работы со словарями (Map) в Kotlin
 *
 * Map - коллекция пар ключ-значение
 * Map - неизменяемый словарь
 * MutableMap - изменяемый словарь
 */

fun main() {
    // Неизменяемый словарь
    val ages = mapOf("Анна" to 25, "Борис" to 30, "Виктор" to 28)
    val empty = emptyMap<String, Int>()

    println("ages: $ages")
    println("empty: $empty")

    // Изменяемый словарь
    val mutableAges = mutableMapOf("Галина" to 22, "Дарья" to 27)
    val hashMap = hashMapOf("a" to 1, "b" to 2)
    val linkedMap = linkedMapOf("x" to 10, "y" to 20) // Сохраняет порядок

    println("mutableAges: $mutableAges")

    // Создание через Pair
    val pairs = mapOf(Pair("ключ1", "значение1"), Pair("ключ2", "значение2"))
    println("pairs: $pairs")

    val scores = mapOf("Алексей" to 95, "Борис" to 87, "Виктор" to 92)

    // По ключу
    println("scores[\"Алексей\"] = ${scores["Алексей"]}")
    println("scores[\"Неизвестный\"] = ${scores["Неизвестный"]}") // null

    // Безопасный доступ
    println("getOrDefault: ${scores.getOrDefault("Неизвестный", 0)}")
    println("getOrElse: ${scores.getOrElse("Неизвестный") { -1 }}")

    // getValue - выбросит исключение если ключа нет
    println("getValue: ${scores.getValue("Алексей")}")

    val users = mutableMapOf("user1" to "Анна", "user2" to "Борис")
    println("До: $users")

    // Добавление
    users["user3"] = "Виктор"
    users.put("user4", "Галина")
    println("После добавления: $users")

    // Изменение
    users["user1"] = "Алиса"
    println("После изменения: $users")

    // Удаление
    users.remove("user2")
    println("После remove: $users")

    // putIfAbsent - добавит только если ключа нет
    users.putIfAbsent("user1", "Новое имя") // Не изменится
    users.putIfAbsent("user5", "Дарья") // Добавится
    println("После putIfAbsent: $users")

    val map = mapOf("a" to 1, "b" to 2, "c" to 3)

    println("map.isEmpty() = ${map.isEmpty()}")
    println("map.size = ${map.size}")
    println("map.containsKey(\"a\") = ${map.containsKey("a")}")
    println("map.containsValue(2) = ${map.containsValue(2)}")
    println("\"a\" in map = ${"a" in map}")

    val fruits = mapOf("apple" to "яблоко", "banana" to "банан", "orange" to "апельсин")

    // По записям (entries)
    println("По entries:")
    for (entry in fruits) {
        println("  ${entry.key} -> ${entry.value}")
    }

    // Деструктуризация
    println("С деструктуризацией:")
    for ((eng, rus) in fruits) {
        println("  $eng = $rus")
    }

    // По ключам
    println("Ключи: ${fruits.keys}")

    // По значениям
    println("Значения: ${fruits.values}")

    // forEach
    println("forEach:")
    fruits.forEach { (key, value) -> println("  $key: $value") }

    val numbers = mapOf("one" to 1, "two" to 2, "three" to 3, "four" to 4)

    // filter
    val filtered = numbers.filter { (_, value) -> value > 2 }
    println("filter { value > 2 }: $filtered")

    // filterKeys / filterValues
    val filteredByKey = numbers.filterKeys { it.length > 3 }
    println("filterKeys { length > 3 }: $filteredByKey")

    // map - преобразование значений
    val doubled = numbers.mapValues { (_, value) -> value * 2 }
    println("mapValues { it * 2 }: $doubled")

    // mapKeys - преобразование ключей
    val upperKeys = numbers.mapKeys { (key, _) -> key.uppercase() }
    println("mapKeys { uppercase() }: $upperKeys")

    val words = listOf("apple", "banana", "apricot", "blueberry", "cherry")

    // Группировка по первой букве
    val grouped = words.groupBy { it.first() }
    println("groupBy первой буквы: $grouped")

    // Подсчёт элементов
    val items = listOf("a", "b", "a", "c", "b", "a")
    val counts = items.groupingBy { it }.eachCount()
    println("Подсчёт элементов: $counts")

    // Телефонная книга
    val phoneBook = mutableMapOf<String, MutableList<String>>()

    fun addPhone(
        name: String,
        phone: String,
    ) {
        phoneBook.getOrPut(name) { mutableListOf() }.add(phone)
    }

    addPhone("Алексей", "+7-900-111-11-11")
    addPhone("Алексей", "+7-900-222-22-22")
    addPhone("Борис", "+7-900-333-33-33")

    println("Телефонная книга:")
    phoneBook.forEach { (name, phones) ->
        println("  $name: ${phones.joinToString(", ")}")
    }
}
