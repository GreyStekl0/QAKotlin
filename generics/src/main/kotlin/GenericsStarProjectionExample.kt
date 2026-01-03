// Пример star-projection (*).
// Это "неизвестный тип", когда нам не важно, что внутри.

class Holder<T>(val value: T)

fun printHolder(holder: Holder<*>) {
    // Мы знаем, что внутри есть value, но его тип неизвестен.
    val v: Any? = holder.value
    println("holder: $v")
}

fun main() {
    println("== star projection ==")
    printHolder(Holder(123))
    printHolder(Holder("text"))
}
