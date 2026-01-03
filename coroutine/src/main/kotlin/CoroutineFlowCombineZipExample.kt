import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.zip
import kotlinx.coroutines.runBlocking

// Пример combine и zip для двух Flow.
fun main() = runBlocking {
    val nums = flowOf(1, 2, 3).onEach { delay(100) }
    val letters = flowOf("A", "B", "C").onEach { delay(150) }

    println("== zip ==")
    // zip комбинирует значения попарно (1-A, 2-B, 3-C).
    nums.zip(letters) { n, s -> "$n$s" }.collect { println(it) }

    println("== combine ==")
    // combine выдает значение при каждом новом элементе любого потока.
    nums.combine(letters) { n, s -> "$n$s" }.collect { println(it) }
}
