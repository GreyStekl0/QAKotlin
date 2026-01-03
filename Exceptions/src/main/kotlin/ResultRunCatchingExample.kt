// Пример Result и runCatching для "безопасного" выполнения.
fun main() {
    println("== Result / runCatching ==")

    val result = runCatching {
        "not a number".toInt()
    }

    // onSuccess/onFailure — удобные коллбеки.
    result
        .onSuccess { println("success: $it") }
        .onFailure { println("failure: ${it.message}") }

    // getOrNull возвращает null при ошибке.
    val valueOrNull = result.getOrNull()
    println("getOrNull: $valueOrNull")

    // getOrElse возвращает значение по умолчанию при ошибке.
    val valueOrDefault = result.getOrElse { -1 }
    println("getOrElse: $valueOrDefault")
}
