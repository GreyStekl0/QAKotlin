// Пример: finally выполняется даже при return.
fun main() {
    println("== finally + return ==")
    val result = doWork()
    println("result: $result")
}

fun doWork(): Int {
    try {
        println("try: считаем")
        return 42
    } finally {
        // Этот блок выполнится, даже если выше был return.
        println("finally: cleanup")
    }
}
