package org.example.collections

/**
 * Демонстрация работы со списками (List) в Kotlin
 *
 * List - неизменяемый список (только чтение)
 * MutableList - изменяемый список
 */

fun main() {
    // Неизменяемый список
    val numbers = listOf(1, 2, 3, 4, 5)
    val names = listOf("Анна", "Борис", "Виктор")
    val empty = emptyList<String>()

    println("numbers: $numbers")
    println("names: $names")
    println("empty: $empty")

    // Изменяемый список
    val mutableNumbers = mutableListOf(1, 2, 3)
    val arrayList = arrayListOf("a", "b", "c")

    println("mutableNumbers: $mutableNumbers")

    println("numbers[0] = ${numbers[0]}") // Первый элемент
    println("numbers.first() = ${numbers.first()}") // Первый элемент
    println("numbers.last() = ${numbers.last()}") // Последний элемент
    println("numbers.size = ${numbers.size}") // Размер

    // Безопасный доступ
    println("numbers.getOrNull(10) = ${numbers.getOrNull(10)}") // null
    println("numbers.getOrElse(10) { -1 } = ${numbers.getOrElse(10) { -1 }}") // -1

    val fruits = mutableListOf("яблоко", "банан")
    println("До: $fruits")

    fruits.add("апельсин") // Добавить в конец
    fruits.add(0, "груша") // Добавить по индексу
    println("После add: $fruits")

    fruits.remove("банан") // Удалить по значению
    fruits.removeAt(0) // Удалить по индексу
    println("После remove: $fruits")

    fruits[0] = "киви" // Изменить элемент
    println("После изменения: $fruits")

    fruits.clear() // Очистить список
    println("После clear: $fruits")

    val list = listOf(1, 2, 3, 4, 5)

    println("list.isEmpty() = ${list.isEmpty()}")
    println("list.isNotEmpty() = ${list.isNotEmpty()}")
    println("3 in list = ${3 in list}")
    println("list.contains(3) = ${list.contains(3)}")
    println("list.indexOf(3) = ${list.indexOf(3)}")

    // map - преобразование каждого элемента
    val doubled = list.map { it * 2 }
    println("map { it * 2 }: $doubled")

    // filter - фильтрация
    val even = list.filter { it % 2 == 0 }
    println("filter { it % 2 == 0 }: $even")

    // sorted - сортировка
    val unsorted = listOf(3, 1, 4, 1, 5, 9, 2, 6)
    println("sorted(): ${unsorted.sorted()}")
    println("sortedDescending(): ${unsorted.sortedDescending()}")

    // reversed - разворот
    println("reversed(): ${list.reversed()}")

    // distinct - уникальные элементы
    val withDuplicates = listOf(1, 2, 2, 3, 3, 3)
    println("distinct(): ${withDuplicates.distinct()}")

    // take / drop
    println("take(3): ${list.take(3)}")
    println("drop(2): ${list.drop(2)}")

    println("sum() = ${list.sum()}")
    println("average() = ${list.average()}")
    println("max() = ${list.max()}")
    println("min() = ${list.min()}")
    println("count() = ${list.count()}")
    println("count { it > 2 } = ${list.count { it > 2 }}")

    // reduce / fold
    val product = list.reduce { acc, i -> acc * i }
    println("reduce (произведение) = $product")

    val sumWithInitial = list.fold(100) { acc, i -> acc + i }
    println("fold(100) (сумма + 100) = $sumWithInitial")

    println("find { it > 3 } = ${list.find { it > 3 }}")
    println("firstOrNull { it > 10 } = ${list.firstOrNull { it > 10 }}")
    println("any { it > 3 } = ${list.any { it > 3 }}")
    println("all { it > 0 } = ${list.all { it > 0 }}")
    println("none { it < 0 } = ${list.none { it < 0 }}")
}
