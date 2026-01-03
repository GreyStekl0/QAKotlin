import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример обработки исключений в корутинах.
// Важно: поведение зависит от того, используем мы launch или async.
fun main() = runBlocking {
    println("== launch + handler ==")

    // Для launch исключения "всплывают" сразу и ловятся CoroutineExceptionHandler.
    val handler = CoroutineExceptionHandler { _, e ->
        println("handler: ${e.message}")
    }

    val job = launch(handler) {
        throw RuntimeException("boom in launch")
    }
    job.join()

    println("== async + await ==")

    // Для async исключение "хранится" внутри Deferred до await().
    // Если await не вызван, исключение может остаться незамеченным.
    val deferred = async {
        throw IllegalStateException("boom in async")
    }
    try {
        deferred.await()
    } catch (e: Exception) {
        println("caught: ${e.message}")
    }

    println("== try/catch внутри ==")

    // Исключение можно обработать прямо внутри корутины.
    // Это часто удобнее, если ошибка должна быть "локальной".
    val job2 = launch {
        try {
            throw RuntimeException("boom inside")
        } catch (e: Exception) {
            println("caught inside: ${e.message}")
        }
    }
    job2.join()
}
