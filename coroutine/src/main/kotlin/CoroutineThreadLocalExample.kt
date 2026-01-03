import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.asContextElement
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример ThreadLocal + asContextElement.
// Это позволяет безопасно переносить ThreadLocal значение между потоками.
fun main() = runBlocking {
    val threadLocal = ThreadLocal<String>()
    threadLocal.set("main")

    println("before: ${threadLocal.get()}")

    val job = launch(Dispatchers.Default + threadLocal.asContextElement("coroutine")) {
        println("inside: ${threadLocal.get()}")
    }

    job.join()

    // Значение в основном потоке остается прежним.
    println("after: ${threadLocal.get()}")
}
