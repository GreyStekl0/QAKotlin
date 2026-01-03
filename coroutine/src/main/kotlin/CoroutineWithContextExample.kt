import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

// Пример различий между withContext и launch.
// withContext — это "переключить контекст и вернуть результат".
// launch — это "запустить параллельно и не вернуть результат".
fun main() = runBlocking {
    println("== withContext ==")

    // withContext переключает контекст и возвращает результат.
    // В отличие от launch, withContext приостанавливает текущую корутину до завершения блока.
    val result = withContext(Dispatchers.Default) {
        // Здесь мы уже в другом пуле потоков.
        println("withContext thread: ${Thread.currentThread().name}")
        // Можно вернуть значение из блока.
        2 + 2
    }
    println("withContext result: $result")

    println("== launch ==")

    // launch запускает корутину "в фоне" и не возвращает результат.
    // Чтобы дождаться окончания, используем job.join().
    val job = launch(Dispatchers.Default) {
        println("launch thread: ${Thread.currentThread().name}")
        delay(100)
        println("launch: done")
    }

    // Ждем, чтобы пример успел завершиться.
    job.join()
}
