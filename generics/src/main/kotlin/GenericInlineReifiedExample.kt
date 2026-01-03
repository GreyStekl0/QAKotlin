// Пример inline + reified: сохраняем тип во время выполнения.

inline fun <reified T> isType(value: Any): Boolean {
    // Благодаря reified можно проверять тип напрямую.
    return value is T
}

inline fun <reified T> castOrNull(value: Any): T? {
    // Без reified такой каст был бы невозможен.
    return value as? T
}

fun main() {
    println("== inline + reified ==")

    println(isType<String>("kotlin"))
    println(isType<Int>("kotlin"))

    println(castOrNull<String>("text"))
    println(castOrNull<Int>("text"))
}
