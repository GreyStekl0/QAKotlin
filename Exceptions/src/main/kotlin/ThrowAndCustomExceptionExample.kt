// Пример собственного исключения.
class InvalidAgeException(message: String) : Exception(message)

// Пример функции, которая валидирует данные и бросает исключение.
fun parseAge(text: String): Int {
    val age = text.toIntOrNull() ?: throw InvalidAgeException("Возраст не число: $text")
    if (age !in 0..150) {
        throw InvalidAgeException("Возраст вне диапазона: $age")
    }
    return age
}

fun main() {
    println("== throw + custom exception ==")
    try {
        println(parseAge("200"))
    } catch (e: InvalidAgeException) {
        println("caught: ${e.message}")
    }
}
