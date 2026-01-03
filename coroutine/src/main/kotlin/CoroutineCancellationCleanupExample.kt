import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

// Пример отмены и "обязательной" очистки в finally.
// NonCancellable позволяет выполнить cleanup даже после отмены.
fun main() = runBlocking {
    val job = launch {
        try {
            repeat(5) { i ->
                delay(100)
                println("work: $i")
            }
        } finally {
            // Этот блок выполнится при отмене.
            // withContext(NonCancellable) гарантирует, что cleanup не будет отменен.
            withContext(NonCancellable) {
                println("cleanup: start")
                delay(100)
                println("cleanup: done")
            }
        }
    }

    delay(250)
    println("parent: cancel job")
    job.cancelAndJoin()
    println("parent: job canceled")
}
