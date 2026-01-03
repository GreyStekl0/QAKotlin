// Пример inline + crossinline + noinline.
// inline позволяет "встроить" код лямбды, но есть ограничения.

inline fun runInline(block: () -> Unit) {
    // Обычная inline-лямбда может делать non-local return (выход из внешней функции).
    block()
}

inline fun runWithCrossinline(crossinline block: () -> Unit) {
    // crossinline запрещает non-local return из этой лямбды.
    val runnable = Runnable {
        // Здесь block может вызываться позже, поэтому non-local return запрещен.
        block()
    }
    runnable.run()
}

inline fun runWithNoinline(
    noinline block: () -> Unit,
    other: () -> Unit
) {
    // noinline не встраивается, его можно передавать как значение.
    val stored: () -> Unit = block
    stored()
    // other будет inline.
    other()
}

fun exampleNonLocalReturn() {
    println("== non-local return ==")
    runInline {
        println("before return")
        // non-local return выходит из exampleNonLocalReturn().
        return
    }
    // Эта строка не выполнится.
    println("after return")
}

fun exampleCrossinline() {
    println("== crossinline ==")
    runWithCrossinline {
        println("inside crossinline")
        // return // ошибка: non-local return запрещен
    }
}

fun exampleNoinline() {
    println("== noinline ==")
    runWithNoinline(
        block = { println("noinline block") },
        other = { println("inline other") }
    )
}

fun main() {
    exampleNonLocalReturn()
    exampleCrossinline()
    exampleNoinline()
}
