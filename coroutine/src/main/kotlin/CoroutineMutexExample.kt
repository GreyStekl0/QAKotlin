import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

// Пример Mutex: защищаем общий счетчик от гонок.
fun main() = runBlocking {
    val mutex = Mutex()
    var counter = 0

    // Создаем много корутин, которые увеличивают общий счетчик.
    coroutineScope {
        repeat(100) {
            launch(Dispatchers.Default) {
                repeat(100) {
                    // withLock гарантирует эксклюзивный доступ.
                    mutex.withLock {
                        counter++
                    }
                }
            }
        }
    }

    // Ожидаем 100 * 100 = 10_000.
    println("counter = $counter")
}
