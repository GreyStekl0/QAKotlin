import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример буферизированного Channel.
// Буфер позволяет продюсеру отправлять несколько элементов без немедленного receive.
fun main() = runBlocking {
    val channel = Channel<Int>(capacity = 2)

    val producer = launch {
        for (i in 1..4) {
            delay(50)
            // trySend не блокирует; если буфер полон, будет ошибка.
            val result = channel.trySend(i)
            if (result.isSuccess) {
                println("sent: $i")
            } else {
                println("dropped: $i")
            }
        }
        channel.close()
    }

    val consumer = launch {
        for (value in channel) {
            delay(150)
            println("received: $value")
        }
    }

    producer.join()
    consumer.join()
}
