import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример Channel: "горячая" очередь между корутинами (producer/consumer).
// В отличие от Flow, Channel начинает передавать данные сразу, без collect().
fun main() =
    runBlocking {
        // Канал без буфера: send приостанавливается, пока значение не будет получено.
        val channel = Channel<Int>()

        // Producer: отправляет значения.
        val producer =
            launch {
                for (i in 1..3) {
                    delay(100)
                    println("send: $i")
                    channel.send(i)
                }
                // Важно закрыть канал, чтобы consumer завершился.
                channel.close()
            }

        // Consumer: читает значения, пока канал открыт.
        val consumer =
            launch {
                for (value in channel) {
                    println("receive: $value")
                }
                println("channel: closed")
            }

        producer.join()
        consumer.join()
    }
