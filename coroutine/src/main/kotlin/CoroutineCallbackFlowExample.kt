import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.channels.awaitClose

// Пример callbackFlow: превращаем callback API в Flow.
private class FakeApi {
    private var job: Job? = null

    fun start(onData: (Int) -> Unit) {
        job = CoroutineScope(Dispatchers.Default).launch {
            for (i in 1..5) {
                delay(100)
                onData(i)
            }
        }
    }

    fun stop() {
        job?.cancel()
    }
}

fun main() = runBlocking {
    val api = FakeApi()

    val flow = callbackFlow {
        // Подписываемся на callback и отправляем значения в Flow.
        api.start { value ->
            // trySend не блокирует и возвращает результат отправки.
            trySend(value)
        }

        // awaitClose вызывается при отмене или завершении коллектора.
        awaitClose {
            api.stop()
        }
    }

    // take(3) — ограничиваем количество полученных значений.
    flow.take(3).collect { value ->
        println("collect: $value")
    }
}
