import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield

// Пример yield: добровольно уступаем выполнение другим корутинам.
fun main() = runBlocking {
    val job1 = launch {
        repeat(3) { i ->
            println("job1: $i")
            // yield приостанавливает текущую корутину и дает шанс другим.
            yield()
        }
    }

    val job2 = launch {
        repeat(3) { i ->
            println("job2: $i")
            yield()
        }
    }

    job1.join()
    job2.join()
}
