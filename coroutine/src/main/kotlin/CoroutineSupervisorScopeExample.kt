import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.supervisorScope

// Пример supervisorScope: ошибка в одной корутине НЕ отменяет другие.
// Это полезно, когда дочерние задачи независимы друг от друга.
// В обычном coroutineScope ошибка одного child отменяет весь scope и остальных child.
fun main() =
    runBlocking {
        println("== supervisorScope ==")

        // Обработчик исключений для launch-корутины.
        // Для launch исключение "всплывает" сразу в handler.
        val handler =
            CoroutineExceptionHandler { _, e ->
                println("handler: ${e.message}")
            }

        supervisorScope {
            // Эта корутина упадет, но не отменит остальных, потому что мы в supervisorScope.
            launch(handler) {
                delay(100)
                println("child-1: бросаем исключение")
                throw RuntimeException("boom")
            }

            // Эта корутина продолжит работу, несмотря на ошибку в child-1.
            launch {
                delay(200)
                println("child-2: продолжаем работать")
            }

            println("parent: оба child запущены")
        }

        // supervisorScope завершится после завершения всех child.
        println("parent: supervisorScope завершен")
    }
