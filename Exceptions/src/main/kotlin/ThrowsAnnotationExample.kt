// Пример @Throws для Java-интеропа.
// В Kotlin checked-exceptions отсутствуют, но аннотация полезна для Java-кода.
@Throws(IllegalArgumentException::class)
fun parsePositiveInt(text: String): Int {
    val value = text.toIntOrNull() ?: throw IllegalArgumentException("Не число: $text")
    require(value > 0) { "Должно быть > 0" }
    return value
}

fun main() {
    println("== @Throws ==")
    try {
        println(parsePositiveInt("-5"))
    } catch (e: IllegalArgumentException) {
        println("caught: ${e.message}")
    }
}
