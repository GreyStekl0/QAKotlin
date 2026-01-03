// Пример 1: расширяем String простой функцией.
fun String.inBrackets(): String {
    // this — объект-получатель (строка, к которой применяем расширение).
    return "[$this]"
}

// Пример 2: расширяем Int вычисляемым свойством.
val Int.isEven: Boolean
    // true, если число делится на 2 без остатка.
    get() = this % 2 == 0

// Пример 3: расширение для nullable-строки.
fun String?.orUnknown(): String {
    // Если строка null, возвращаем "UNKNOWN", иначе — саму строку.
    return this ?: "UNKNOWN"
}

// Пример 4: простое обобщенное расширение для списка.
fun <T> List<T>.secondOrNull(): T? {
    // Если элементов меньше двух — возвращаем null.
    return if (size >= 2) this[1] else null
}

fun main() {
    // Используем расширение для String.
    val word = "kotlin"
    // Печатаем результат inBrackets().
    println(word.inBrackets())

    // Используем расширение-свойство для Int.
    val number = 6
    // Печатаем, чётное ли число.
    println("isEven: ${number.isEven}")

    // Используем расширение для nullable-строки.
    val maybeText: String? = null
    // Печатаем значение с подстановкой по умолчанию.
    println("orUnknown: ${maybeText.orUnknown()}")

    // Используем расширение для списка.
    val items = listOf("a", "b", "c")
    // Печатаем второй элемент или null.
    println("secondOrNull: ${items.secondOrNull()}")
}
