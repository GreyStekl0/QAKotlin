import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

// Примеры backpressure в Flow: buffer, conflate, collectLatest.
fun main() = runBlocking {
    val source = flow {
        for (i in 1..3) {
            delay(100)
            emit(i)
        }
    }

    println("== buffer ==")
    // buffer позволяет эмиттеру "убежать вперед", пока потребитель медленный.
    source.buffer().collect { value ->
        delay(200)
        println("buffer collect: $value")
    }

    println("== conflate ==")
    // conflate пропускает промежуточные значения, оставляя только последнее.
    source.conflate().collect { value ->
        delay(200)
        println("conflate collect: $value")
    }

    println("== collectLatest ==")
    // collectLatest отменяет обработку предыдущего значения, если пришло новое.
    source.collectLatest { value ->
        println("collectLatest start: $value")
        delay(200)
        println("collectLatest done: $value")
    }
}
