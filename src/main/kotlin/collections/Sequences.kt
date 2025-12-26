package org.example.collections

/**
 * Демонстрация работы с последовательностями (Sequence) в Kotlin
 *
 * Sequence - ленивая коллекция, вычисляет элементы по требованию
 * Эффективна для больших коллекций и цепочек операций
 */

fun main() {
    // Из коллекции
    val listSeq = listOf(1, 2, 3, 4, 5).asSequence()

    // Через sequenceOf
    val seq = sequenceOf(1, 2, 3, 4, 5)

    // Через generateSequence
    val naturals = generateSequence(1) { it + 1 } // Бесконечная!
    println("Первые 5 натуральных: ${naturals.take(5).toList()}")

    // Последовательность Фибоначчи
    val fibonacci =
        generateSequence(Pair(0, 1)) { Pair(it.second, it.first + it.second) }
            .map { it.first }
    println("Первые 10 чисел Фибоначчи: ${fibonacci.take(10).toList()}")

    // Через sequence builder
    val customSeq =
        sequence {
            yield(1)
            yield(2)
            yieldAll(listOf(3, 4, 5))
        }
    println("Custom sequence: ${customSeq.toList()}")

    val numbers = listOf(1, 2, 3, 4, 5)

    // List (нетерпеливый) - каждая операция создаёт новый список
    println("List операции:")
    val listResult =
        numbers
            .map {
                println("  List map: $it")
                it * 2
            }.filter {
                println("  List filter: $it")
                it > 4
            }
    println("List результат: $listResult")

    // Sequence (ленивый) - элементы обрабатываются по одному
    println("\nSequence операции:")
    val seqResult =
        numbers
            .asSequence()
            .map {
                println("  Seq map: $it")
                it * 2
            }.filter {
                println("  Seq filter: $it")
                it > 4
            }.toList() // Терминальная операция запускает вычисление
    println("Sequence результат: $seqResult")

    // List - обработает ВСЕ элементы
    println("List first:")
    val listFirst =
        (1..10)
            .toList()
            .map {
                println("  List обработка: $it")
                it * 2
            }.first { it > 10 }
    println("Результат: $listFirst")

    // Sequence - остановится как найдёт
    println("\nSequence first:")
    val seqFirst =
        (1..10)
            .asSequence()
            .map {
                println("  Seq обработка: $it")
                it * 2
            }.first { it > 10 }
    println("Результат: $seqFirst")

    val sequence = sequenceOf(1, 2, 3, 4, 5)

    // Терминальные операции запускают вычисление
    println("toList(): ${sequence.toList()}")
    println("toSet(): ${sequence.toSet()}")
    println("first(): ${sequence.first()}")
    println("count(): ${sequence.count()}")
    println("sum(): ${sequence.sumOf { it }}")
    println("any { > 3 }: ${sequence.any { it > 3 }}")

    // Степени двойки
    val powersOfTwo = generateSequence(1) { it * 2 }
    println("Первые 10 степеней двойки: ${powersOfTwo.take(10).toList()}")

    // Квадраты чисел
    val squares = generateSequence(1) { it + 1 }.map { it * it }
    println("Первые 10 квадратов: ${squares.take(10).toList()}")
}
