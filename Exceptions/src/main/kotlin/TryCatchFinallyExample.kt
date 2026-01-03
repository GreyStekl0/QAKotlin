// Пример try/catch/finally и порядка обработки исключений.
fun main() {
    println("== try/catch/finally ==")

    try {
        val number = "42a".toInt() // NumberFormatException
        println("number = $number")
    } catch (e: NumberFormatException) {
        // Ловим конкретный тип исключения.
        println("catch NumberFormatException: ${e.message}")
    } catch (e: Exception) {
        // Общий catch должен быть ниже, иначе "съест" специфичные исключения.
        println("catch Exception: ${e.message}")
    } finally {
        // finally выполняется всегда: и при успехе, и при ошибке.
        println("finally: cleanup")
    }
}
