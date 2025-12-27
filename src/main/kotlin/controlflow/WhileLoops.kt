package controlflow

/**
 * Примеры использования while и do-while в Kotlin
 *
 * while - цикл с предусловием (сначала проверка, потом выполнение)
 * do-while - цикл с постусловием (сначала выполнение, потом проверка)
 */

fun main() {
    // while
    var counter = 1
    while (counter <= 5) {
        println("Итерация: $counter")
        counter++
    }

    // do-while
    var num = 1
    do {
        println("Число: $num")
        num++
    } while (num <= 5)

    // Разница: do-while выполнится хотя бы раз, даже если условие false

    var x = 10
    while (x < 5) {
        println("while: это не выведется, т.к. x=10 > 5")
    }

    var y = 10
    do {
        println("do-while: это выведется один раз, хотя y=10 > 5")
    } while (y < 5)

    // break
    var i = 1
    while (true) { // бесконечный цикл
        println("i = $i")
        if (i >= 5) {
            println("Выходим из цикла!")
            break // выход из цикла
        }
        i++
    }

    // continue
    var j = 0
    while (j < 10) {
        j++
        if (j % 2 == 0) {
            continue // пропускаем чётные числа
        }
        println("Нечётное число: $j")
    }

    // метки

    // break с меткой - выход из внешнего цикла
    outer@ while (true) {
        var inner = 0
        while (true) {
            inner++
            println("inner = $inner")
            if (inner >= 3) {
                println("Выходим из ВНЕШНЕГО цикла")
                break@outer // выход из цикла с меткой outer
            }
        }
    }

    // continue с меткой
    println("\n=== continue с меткой ===")
    var row = 0
    outer@ while (row < 3) {
        row++
        var col = 0
        while (col < 3) {
            col++
            if (col == 2) {
                continue@outer // переход к следующей итерации внешнего цикла
            }
            println("row=$row, col=$col")
        }
    }
}
