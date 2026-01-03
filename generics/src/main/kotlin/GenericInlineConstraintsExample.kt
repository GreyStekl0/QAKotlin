// Пример reified + ограничение типов (upper bound).
// Можно ограничивать reified T.

inline fun <reified T : Number> parseNumberOrNull(text: String): T? {
    val value = text.toDoubleOrNull() ?: return null
    // Простейшая демонстрация: приводим к нужному типу через when.
    return when (T::class) {
        Int::class -> value.toInt() as T
        Long::class -> value.toLong() as T
        Double::class -> value as T
        Float::class -> value.toFloat() as T
        else -> null
    }
}

fun main() {
    println("== reified + bounds ==")
    println(parseNumberOrNull<Int>("10"))
    println(parseNumberOrNull<Double>("3.14"))
    println(parseNumberOrNull<Long>("oops"))
}
