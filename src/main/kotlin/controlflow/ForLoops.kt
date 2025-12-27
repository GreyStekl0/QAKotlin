package controlflow

/**
 * Примеры использования for в Kotlin
 *
 * for в Kotlin работает ТОЛЬКО с итераторами (итерируемыми объектами).
 * Классический for(i=0; i<n; i++) из Java/C НЕ поддерживается.
 * Вместо него используются диапазоны (ranges).
 */

fun main() {
    for (i in 1..5) {
        print("$i ") // 1 2 3 4 5
    }
    println()

    for (i in 1 until 5) {
        print("$i ") // 1 2 3 4 (без 5!)
    }
    println()

    for (i in 5 downTo 1) {
        print("$i ") // 5 4 3 2 1
    }
    println()

    for (i in 0..10 step 2) {
        print("$i ") // 0 2 4 6 8 10
    }
    println()

    for (i in 10 downTo 0 step 3) {
        print("$i ") // 10 7 4 1
    }
    println()

    val fruits = listOf("яблоко", "банан", "апельсин")
    for (fruit in fruits) {
        println("Фрукт: $fruit")
    }

    val numbers = arrayOf(10, 20, 30, 40)
    for (num in numbers) {
        print("$num ")
    }
    println()

    val colors = listOf("красный", "зелёный", "синий")
    for ((index, color) in colors.withIndex()) {
        println("$index: $color")
    }

    println("\n=== indices (только индексы) ===")
    for (i in colors.indices) {
        println("Индекс $i: ${colors[i]}")
    }

    val capitals =
        mapOf(
            "Россия" to "Москва",
            "Франция" to "Париж",
            "Япония" to "Токио",
        )

    for ((country, capital) in capitals) {
        println("Столица $country - $capital")
    }

    val text = "Kotlin"
    for (char in text) {
        print("$char-") // K-o-t-l-i-n-
    }
    println()

    for (i in 1..10) {
        if (i == 6) {
            println("Остановка на $i")
            break
        }
        print("$i ")
    }
    println()

    for (i in 1..10) {
        if (i % 2 == 0) continue // пропускаем чётные
        print("$i ") // 1 3 5 7 9
    }
    println()

    outer@ for (i in 1..3) {
        for (j in 1..3) {
            if (i == 2 && j == 2) {
                println("Выход из внешнего цикла при i=$i, j=$j")
                break@outer
            }
            println("i=$i, j=$j")
        }
    }

    println("\n=== repeat() ===")
    repeat(3) { iteration ->
        println("Повторение №$iteration") // 0, 1, 2
    }

    // Без использования параметра
    repeat(5) {
        print("* ")
    }
    println()

    val items = listOf("A", "B", "C")

    // Традиционный for
    for (item in items) {
        print("$item ")
    }
    println()

    // forEach (функциональный стиль)
    items.forEach { item ->
        print("$item ")
    }
    println()

    // forEachIndexed
    items.forEachIndexed { index, item ->
        print("$index:$item ")
    }
}
