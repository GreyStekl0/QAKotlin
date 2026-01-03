import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

// Пример блокирующего и неблокирующего подхода.
fun main() = runBlocking {
    println("== blocking ==")
    val blockingTime = measureTimeMillis {
        repeat(3) { i ->
            // Thread.sleep блокирует поток.
            Thread.sleep(100)
            println("blocking $i")
        }
    }
    println("blocking time: $blockingTime ms")

    println("== non-blocking ==")
    val nonBlockingTime = measureTimeMillis {
        // launch запускает корутины конкурентно.
        repeat(3) { i ->
            launch {
                // delay не блокирует поток, а приостанавливает корутину.
                delay(100)
                println("non-blocking $i")
            }
        }
    }
    // Дадим корутинам завершиться.
    delay(200)
    println("non-blocking time (launch setup): $nonBlockingTime ms")
}
