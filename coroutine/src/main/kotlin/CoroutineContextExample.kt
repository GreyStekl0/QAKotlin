import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.coroutineContext

// Пример CoroutineContext: имя корутины и Job.
// CoroutineContext — это набор элементов (Job, Dispatcher, CoroutineName и т.д.).
fun main() = runBlocking(CoroutineName("parent")) {
    // Получаем элемент CoroutineName из контекста текущей корутины.
    println("parent name: ${coroutineContext[CoroutineName]}")

    // Job отвечает за жизненный цикл корутины (активность, отмена).
    val parentJob = coroutineContext[Job]
    println("parent job active: ${parentJob?.isActive}")

    // Дочерняя корутина наследует контекст родителя и может добавить свой элемент.
    val childJob = launch(CoroutineName("child")) {
        println("child name: ${coroutineContext[CoroutineName]}")
        println("child job active: ${coroutineContext[Job]?.isActive}")
    }

    childJob.join()
}
