package org.example.collections

/**
 * Демонстрация работы с множествами (Set) в Kotlin
 *
 * Set - коллекция уникальных элементов (без дубликатов)
 * Set - неизменяемое множество
 * MutableSet - изменяемое множество
 */

fun main() {
    // Неизменяемое множество
    val numbers = setOf(1, 2, 3, 4, 5)
    val withDuplicates = setOf(1, 1, 2, 2, 3, 3) // Дубликаты игнорируются
    val empty = emptySet<String>()

    println("numbers: $numbers")
    println("withDuplicates: $withDuplicates") // {1, 2, 3}
    println("empty: $empty")

    // Изменяемое множество
    val mutableSet = mutableSetOf("a", "b", "c")
    val hashSet = hashSetOf(1, 2, 3) // HashSet
    val linkedSet = linkedSetOf(3, 1, 2) // Сохраняет порядок добавления

    println("mutableSet: $mutableSet")
    println("hashSet: $hashSet")
    println("linkedSet: $linkedSet")

    val fruits = mutableSetOf("яблоко", "банан", "апельсин")
    println("До: $fruits")

    // Добавление
    fruits.add("груша")
    println("После add(\"груша\"): $fruits")

    // Добавление дубликата - ничего не произойдёт
    val added = fruits.add("яблоко")
    println("add(\"яблоко\") вернул: $added") // false
    println("После повторного add: $fruits")

    // Удаление
    fruits.remove("банан")
    println("После remove(\"банан\"): $fruits")

    val set = setOf(1, 2, 3, 4, 5)

    println("set.contains(3) = ${set.contains(3)}")
    println("3 in set = ${3 in set}")
    println("set.isEmpty() = ${set.isEmpty()}")
    println("set.size = ${set.size}")

    val setA = setOf(1, 2, 3, 4, 5)
    val setB = setOf(4, 5, 6, 7, 8)

    // Объединение (union)
    val union = setA union setB
    println("A union B: $union") // {1, 2, 3, 4, 5, 6, 7, 8}

    // Пересечение (intersect)
    val intersect = setA intersect setB
    println("A intersect B: $intersect") // {4, 5}

    // Разность (subtract)
    val subtract = setA subtract setB
    println("A subtract B: $subtract") // {1, 2, 3}

    // Симметрическая разность (элементы только в одном из множеств)
    val symmetricDiff = (setA - setB) + (setB - setA)
    println("Симметрическая разность: $symmetricDiff") // {1, 2, 3, 6, 7, 8}

    val numSet = setOf(3, 1, 4, 1, 5, 9, 2, 6)

    // Сортировка (возвращает List)
    println("sorted(): ${numSet.sorted()}")
    println("sortedDescending(): ${numSet.sortedDescending()}")

    // map (возвращает List)
    val doubled = numSet.map { it * 2 }
    println("map { it * 2 }: $doubled")

    // filter (возвращает List)
    val even = numSet.filter { it % 2 == 0 }
    println("filter (чётные): $even")

    // Преобразование в другие коллекции
    val list = numSet.toList()
    val mutable = numSet.toMutableSet()
    println("toList(): $list")

    // Подсчёт уникальных слов
    val text = "кот собака кот птица собака кот"
    val words = text.split(" ").toSet()
    println("Текст: \"$text\"")
    println("Уникальные слова: $words")
    println("Количество уникальных: ${words.size}")

    // Проверка подписчиков на двух каналах
    val channel1 = setOf("Анна", "Борис", "Виктор", "Галина")
    val channel2 = setOf("Виктор", "Дарья", "Галина", "Евгений")

    println("\nПодписчики канала 1: $channel1")
    println("Подписчики канала 2: $channel2")
    println("Подписаны на оба: ${channel1 intersect channel2}")
    println("Подписаны хотя бы на один: ${channel1 union channel2}")
    println("Только на канал 1: ${channel1 - channel2}")
}
