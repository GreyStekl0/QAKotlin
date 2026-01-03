import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.selects.select

// Пример select: получаем результат той корутины, которая завершится первой.
fun main() = runBlocking {
    val slow = async {
        delay(200)
        "slow"
    }
    val fast = async {
        delay(100)
        "fast"
    }

    // select ожидает первое доступное событие.
    val first = select<String> {
        slow.onAwait { it }
        fast.onAwait { it }
    }
    println("first = $first")

    // Остальные результаты можно получить обычным await().
    println("second = ${slow.await()}")
}
