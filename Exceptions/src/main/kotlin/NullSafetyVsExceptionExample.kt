// Пример: null-безопасность vs исключения.
data class User(val name: String?)

fun main() {
    println("== null safety ==")

    val user = User(name = null)

    // Безопасный вызов: вернет null, если name == null.
    val lengthOrNull = user.name?.length
    println("lengthOrNull: $lengthOrNull")

    // Элвис-оператор: подставляем значение по умолчанию.
    val safeName = user.name ?: "Unknown"
    println("safeName: $safeName")

    // Элвис + throw: превращаем null в исключение.
    val name = user.name ?: throw IllegalStateException("Имя обязательно")
    println("name: $name")
}
