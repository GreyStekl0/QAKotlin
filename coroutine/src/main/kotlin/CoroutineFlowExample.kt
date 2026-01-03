import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.runBlocking

// Пример Flow: поток значений, который запускается при сборе (cold stream).
// "Cold" означает, что без collect() ничего не происходит.
fun main() = runBlocking {
    // flow { } описывает, как генерировать значения.
    val numbers = flow {
        println("flow: start")
        for (i in 1..3) {
            delay(100) // не блокирует поток, а приостанавливает корутину
            emit(i)    // отправляем значение в поток
        }
    }

    // Операторы map/filter преобразуют и фильтруют значения.
    // flowOn меняет контекст генерации (эмиттера).
    numbers
        .map { it * 2 }
        .filter { it > 2 }
        .flowOn(Dispatchers.Default)
        .onStart { println("flow: onStart") }
        .onCompletion { println("flow: onCompletion") }
        // collect запускает Flow и получает значения.
        .collect { value ->
            println("collect: $value")
        }
}
