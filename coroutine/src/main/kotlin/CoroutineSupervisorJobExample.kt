import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример SupervisorJob: ошибка в одной корутине не отменяет соседние.
// SupervisorJob похож на supervisorScope, но задается на уровне CoroutineScope.
fun main() = runBlocking {
    println("== SupervisorJob ==")

    val handler = CoroutineExceptionHandler { _, e ->
        println("handler: ${e.message}")
    }

    // Создаем scope с SupervisorJob.
    // Ошибка в одном child не отменит весь scope.
    val scope = CoroutineScope(Dispatchers.Default + SupervisorJob())

    // Первая корутина падает с ошибкой.
    val failed = scope.launch(handler) {
        delay(100)
        println("child-1: throw")
        throw RuntimeException("boom")
    }

    // Вторая корутина продолжает работать.
    val survivor = scope.launch {
        repeat(3) { i ->
            delay(150)
            println("child-2: tick $i")
        }
    }

    failed.join()
    survivor.join()
    println("parent: завершили все child")
}
