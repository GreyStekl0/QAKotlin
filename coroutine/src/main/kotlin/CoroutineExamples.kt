import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

// Базовые примеры корутин: runBlocking, launch, async/await, coroutineScope, отмена, диспетчеры, таймаут.
// Файл сделан максимально простым и пошаговым, чтобы видеть ключевые идеи.
// Важно: порядок вывода не гарантируется, потому что корутины выполняются конкурентно.

// Пример suspend-функции: ее можно вызывать только из корутины или другой suspend-функции.
// delay не блокирует поток, а приостанавливает корутину и освобождает поток для других задач.
// Такой код выглядит как синхронный, но выполняется неблокирующе.
suspend fun loadData(id: Int): String {
    delay(200)
    return "data-$id"
}

// Пример launch: "запускаем и не возвращаем значение".
// launch возвращает Job, с помощью которого можно отменить или дождаться завершения.
// coroutineScope нужен, чтобы эта функция не завершилась раньше дочерней корутины.
suspend fun exampleLaunch() = coroutineScope {
    val job = launch {
        delay(300)
        println("launch: готово")
    }
    // Мы продолжаем работу, пока дочерняя корутина выполняется.
    println("launch: продолжаем, пока child работает")
    // join() приостанавливает текущую корутину до завершения Job.
    job.join()
}

// Пример async/await: "запускаем и получаем значение".
// async возвращает Deferred, а await() приостанавливается до получения результата.
// Такой подход удобно использовать для параллельной загрузки данных.
suspend fun exampleAsync() = coroutineScope {
    val first = async { loadData(1) }
    val second = async { loadData(2) }
    // Оба await() выполнятся после окончания соответствующих корутин.
    println("async: ${first.await()} + ${second.await()}")
}

// Пример структурной конкуренции: coroutineScope ждет все дочерние корутины.
// Это защищает от "утечек" корутин, когда родитель завершился, а дети остались.
// Порядок вывода не гарантируется, потому что корутины работают конкурентно.
suspend fun exampleScope() = coroutineScope {
    launch {
        delay(100)
        println("scope: child-1")
    }
    launch {
        delay(50)
        println("scope: child-2")
    }
    println("scope: parent")
}

// Пример отмены: cancelAndJoin прерывает выполнение и ждет завершения.
// Отмена кооперативна: корутина должна проверять отмену (delay делает это автоматически).
// Если внутри корутины нет приостанавливающих точек, она может не отмениться сразу.
suspend fun exampleCancellation() = coroutineScope {
    val job = launch {
        repeat(5) { i ->
            delay(100)
            println("cancel: tick $i")
        }
    }
    delay(250)
    // Отменяем корутину и дожидаемся ее завершения.
    job.cancelAndJoin()
    println("cancel: отменено")
}

// Пример выбора диспетчера (пул потоков).
// Dispatchers.Default подходит для CPU-задач, Dispatchers.IO — для блокирующего I/O.
// withContext переключает контекст и "ждет" результат блока.
suspend fun exampleDispatchers() {
    withContext(Dispatchers.Default) {
        println("dispatcher Default: ${Thread.currentThread().name}")
    }
    withContext(Dispatchers.IO) {
        println("dispatcher IO: ${Thread.currentThread().name}")
    }
}

// Пример ограничения по времени: withTimeoutOrNull вернет null при таймауте.
// Если хотим выбросить исключение, используем withTimeout.
suspend fun exampleTimeout() {
    val result = withTimeoutOrNull(150) {
        delay(300)
        "done"
    }
    println("timeout: ${result ?: "время вышло"}")
}

fun main() = runBlocking {
    // runBlocking запускает корутину и блокирует текущий поток до ее завершения.
    // Так удобно демонстрировать suspend-функции в main или в тестах.
    println("== launch ==")
    exampleLaunch()

    println("== async/await ==")
    exampleAsync()

    println("== coroutineScope ==")
    exampleScope()

    println("== cancellation ==")
    exampleCancellation()

    println("== dispatchers ==")
    exampleDispatchers()

    println("== timeout ==")
    exampleTimeout()
}
