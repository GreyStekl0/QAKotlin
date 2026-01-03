import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример иерархии Job: отмена родителя отменяет детей.
fun main() = runBlocking {
    val parent = launch {
        val child = launch {
            try {
                repeat(5) { i ->
                    delay(100)
                    println("child: $i")
                }
            } finally {
                println("child: canceled")
            }
        }

        delay(250)
        println("parent: cancel")
        // Отмена родительской корутины отменяет ребенка.
        this.cancel()
        child.join()
    }

    parent.join()
}
