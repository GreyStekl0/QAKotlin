import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// Пример жизненного цикла CoroutineScope.
// Идея: у scope есть "срок жизни". Когда scope отменен, все его корутины тоже отменяются.
// В реальных приложениях scope обычно привязан к жизненному циклу экрана/компонента.
fun main() = runBlocking {
    // Создаем отдельный scope с собственным контекстом.
    // Здесь используем Dispatchers.Default для фоновой работы.
    val scope = CoroutineScope(Dispatchers.Default)

    val job = scope.launch {
        var tick = 0
        // isActive = true, пока корутина не отменена.
        // Проверка isActive — простой способ "кооперативной" отмены.
        while (isActive) {
            delay(100)
            println("tick: $tick")
            tick++
        }
        // Этот код выполнится после отмены (после выхода из цикла).
        println("child: завершилась")
    }

    // Даем корутине поработать.
    delay(350)
    println("parent: отменяем scope")

    // Отмена scope отменяет все дочерние корутины.
    scope.cancel()
    job.join()
    println("parent: scope отменен")
}
