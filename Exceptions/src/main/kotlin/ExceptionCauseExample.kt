// Пример причины (cause) и оборачивания исключений.
fun main() {
    println("== exception cause ==")

    try {
        parsePort("not-a-number")
    } catch (e: Exception) {
        // Внешняя ошибка, внутри причина (cause).
        println("outer: ${e.message}")
        println("cause: ${e.cause?.message}")
    }
}

fun parsePort(text: String): Int {
    return try {
        text.toInt()
    } catch (e: NumberFormatException) {
        // Оборачиваем исходную ошибку как причину (cause).
        throw IllegalArgumentException("Порт должен быть числом: $text", e)
    }
}
