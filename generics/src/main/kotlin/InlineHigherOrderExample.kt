// Пример inline-функции для избежания лишнего создания объектов.

inline fun measure(name: String, block: () -> Unit) {
    // inline позволяет "встроить" тело лямбды прямо сюда.
    println("start: $name")
    block()
    println("end: $name")
}

fun main() {
    println("== inline higher-order ==")
    measure("task") {
        println("doing work")
    }
}
