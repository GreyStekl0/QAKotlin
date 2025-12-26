package org.example.collections

/**
 * Демонстрация основных операций над коллекциями в Kotlin
 */

fun main() {
    println("=== Операции над коллекциями ===\n")

    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    // map - преобразование каждого элемента
    val squares = numbers.map { it * it }
    println("map { it * it }: $squares")

    // mapIndexed - с индексом
    val indexed = numbers.mapIndexed { index, value -> "$index:$value" }
    println("mapIndexed: $indexed")

    // mapNotNull - отфильтровывает null
    val strings = listOf("1", "two", "3", "four")
    val parsed = strings.mapNotNull { it.toIntOrNull() }
    println("mapNotNull (parse int): $parsed")

    // flatMap - разворачивает вложенные коллекции
    val nested = listOf(listOf(1, 2), listOf(3, 4), listOf(5, 6))
    val flat = nested.flatMap { it }
    println("flatMap: $flat")

    // flatten - разворачивает вложенные коллекции
    println("flatten: ${nested.flatten()}")

    // filter
    val even = numbers.filter { it % 2 == 0 }
    println("filter (чётные): $even")

    // filterNot
    val odd = numbers.filterNot { it % 2 == 0 }
    println("filterNot (нечётные): $odd")

    // filterIndexed
    val everySecond = numbers.filterIndexed { index, _ -> index % 2 == 0 }
    println("filterIndexed (каждый второй): $everySecond")

    // partition - разделение на две группы
    val (evens, odds) = numbers.partition { it % 2 == 0 }
    println("partition: чётные=$evens, нечётные=$odds")

    println("take(3): ${numbers.take(3)}")
    println("takeLast(3): ${numbers.takeLast(3)}")
    println("takeWhile { < 5 }: ${numbers.takeWhile { it < 5 }}")

    println("drop(3): ${numbers.drop(3)}")
    println("dropLast(3): ${numbers.dropLast(3)}")
    println("dropWhile { < 5 }: ${numbers.dropWhile { it < 5 }}")

    println("slice(2..5): ${numbers.slice(2..5)}")

    val unsorted = listOf(3, 1, 4, 1, 5, 9, 2, 6)
    println("Исходный: $unsorted")
    println("sorted(): ${unsorted.sorted()}")
    println("sortedDescending(): ${unsorted.sortedDescending()}")

    // Сортировка по критерию
    val words = listOf("banana", "apple", "cherry", "date")
    println("sortedBy длины: ${words.sortedBy { it.length }}")
    println("sortedByDescending: ${words.sortedByDescending { it.length }}")

    // Сортировка с компаратором
    val sortedCustom = words.sortedWith(compareBy({ it.length }, { it }))
    println("sortedWith (длина, затем алфавит): $sortedCustom")

    val people = listOf("Anna", "Alex", "Bob", "Alice", "Brian")

    // groupBy
    val byFirstLetter = people.groupBy { it.first() }
    println("groupBy первой буквы: $byFirstLetter")

    // chunked - разбиение на части
    println("chunked(3): ${numbers.chunked(3)}")

    // windowed - скользящее окно
    println("windowed(3): ${numbers.windowed(3)}")
    println("windowed(3, step=2): ${numbers.windowed(3, step = 2)}")

    // zipWithNext
    println("zipWithNext: ${numbers.take(5).zipWithNext()}")

    val list1 = listOf(1, 2, 3)
    val list2 = listOf(4, 5, 6)

    // Конкатенация
    println("list1 + list2: ${list1 + list2}")

    // zip - объединение в пары
    val names = listOf("Анна", "Борис", "Виктор")
    val ages = listOf(25, 30, 28)
    val zipped = names.zip(ages)
    println("zip: $zipped")

    // zip с трансформацией
    val info = names.zip(ages) { name, age -> "$name ($age лет)" }
    println("zip с трансформацией: $info")

    // unzip - разделение пар
    val (unzippedNames, unzippedAges) = zipped.unzip()
    println("unzip: names=$unzippedNames, ages=$unzippedAges")

    println("sum(): ${numbers.sum()}")
    println("average(): ${numbers.average()}")
    println("max(): ${numbers.max()}")
    println("min(): ${numbers.min()}")
    println("count(): ${numbers.count()}")

    // maxBy / minBy
    println("maxBy длины: ${words.maxBy { it.length }}")
    println("minBy длины: ${words.minBy { it.length }}")

    // reduce
    val product = numbers.reduce { acc, n -> acc * n }
    println("reduce (произведение): $product")

    // fold (с начальным значением)
    val sumPlusTen = numbers.fold(10) { acc, n -> acc + n }
    println("fold(10) + sum: $sumPlusTen")

    // joinToString
    val joined = words.joinToString(separator = " | ", prefix = "[", postfix = "]")
    println("joinToString: $joined")

    // Проверки
    println("any { > 5 }: ${numbers.any { it > 5 }}")
    println("all { > 0 }: ${numbers.all { it > 0 }}")
    println("none { < 0 }: ${numbers.none { it < 0 }}")
    println("contains(5): ${numbers.contains(5)}")
    println("5 in numbers: ${5 in numbers}")
}
