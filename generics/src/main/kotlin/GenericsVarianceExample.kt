// Пример вариативности: out (ковариантность) и in (контравариантность).

// Producer только отдает значения, поэтому out (можно читать T).
class Producer<out T>(private val value: T) {
    fun produce(): T = value
}

// Consumer только принимает значения, поэтому in (можно писать T).
class Consumer<in T> {
    fun consume(value: T) {
        println("consume: $value")
    }
}

fun main() {
    println("== variance ==")

    val stringProducer: Producer<String> = Producer("text")
    val anyProducer: Producer<Any> = stringProducer
    println(anyProducer.produce())

    val anyConsumer: Consumer<Any> = Consumer()
    val stringConsumer: Consumer<String> = anyConsumer
    stringConsumer.consume("hello")
}
