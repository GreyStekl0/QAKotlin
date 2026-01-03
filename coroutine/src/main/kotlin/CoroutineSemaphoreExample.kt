import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit

// Пример Semaphore: ограничиваем количество параллельных задач.
fun main() = runBlocking {
    // Разрешаем одновременно максимум 2 "работника".
    val semaphore = Semaphore(permits = 2)

    repeat(5) { index ->
        launch {
            // withPermit блокирует вход, если нет свободного "разрешения".
            semaphore.withPermit {
                println("start $index")
                delay(200)
                println("end $index")
            }
        }
    }
}
