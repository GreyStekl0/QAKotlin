import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.runBlocking

// Пример обработки ошибок в Flow: retry + catch.
fun main() = runBlocking {
    var attempt = 0

    val unstable = flow {
        attempt++
        emit("value-1 (attempt $attempt)")
        // Имитируем ошибку на первой попытке.
        if (attempt == 1) error("boom")
        emit("value-2 (attempt $attempt)")
    }

    unstable
        // retry повторит сбор при ошибке указанное число раз.
        .retry(1)
        // catch перехватывает исключения после retry.
        .catch { e -> emit("caught: ${e.message}") }
        .collect { println(it) }
}
