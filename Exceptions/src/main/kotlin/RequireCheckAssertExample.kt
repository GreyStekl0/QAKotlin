// Пример require/check/assert.
fun main() {
    println("== require/check/assert ==")

    val input = ""

    try {
        // require проверяет аргументы и бросает IllegalArgumentException.
        require(input.isNotBlank()) { "input пустой" }
    } catch (e: IllegalArgumentException) {
        println("require: ${e.message}")
    }

    try {
        val state = false
        // check проверяет состояние и бросает IllegalStateException.
        check(state) { "неверное состояние" }
    } catch (e: IllegalStateException) {
        println("check: ${e.message}")
    }

    // assert бросает AssertionError, но работает только при -ea (enable assertions).
    // По умолчанию assertions в JVM отключены.
    assert(1 + 1 == 3) { "assert: неверная математика" }
    println("assert: выполнен (если -ea включен)")
}
