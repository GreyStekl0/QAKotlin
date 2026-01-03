import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример StateFlow и SharedFlow.
// StateFlow хранит актуальное состояние (последнее значение),
// SharedFlow — поток событий без обязательного "последнего состояния".
// StateFlow всегда имеет значение, SharedFlow может быть "пустым".
fun main() = runBlocking {
    println("== StateFlow ==")

    val state = MutableStateFlow(0) // начальное значение обязательно
    val stateJob = launch {
        // take(3) остановит сбор после трех значений.
        state.take(3).collect { value ->
            println("state: $value")
        }
    }

    // Изменяем состояние.
    // Новые значения приходят всем подписчикам.
    state.value = 1
    state.value = 2
    stateJob.join()

    println("== SharedFlow (без replay) ==")

    val events = MutableSharedFlow<String>(replay = 0)
    val eventsJob = launch {
        // События приходят только после подписки.
        events.take(2).collect { value ->
            println("event: $value")
        }
    }
    events.emit("A")
    events.emit("B")
    eventsJob.join()

    println("== SharedFlow (с replay=1) ==")

    // replay=1 хранит последнее событие для новых подписчиков.
    val replayed = MutableSharedFlow<String>(replay = 1)
    // tryEmit не приостанавливает корутину, просто кладет значение в буфер.
    replayed.tryEmit("early")

    val replayJob = launch {
        replayed.take(1).collect { value ->
            println("replay: $value")
        }
    }
    replayJob.join()
}
