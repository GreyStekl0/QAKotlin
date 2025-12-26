package org.example.types

/**
 * Демонстрация Null Safety в Kotlin
 *
 * В Kotlin типы по умолчанию не могут быть null.
 * Чтобы разрешить null, нужно добавить ? к типу.
 */

fun main() {
    // Non-null тип - не может быть null
    val name: String = "Алексей"
    // val name2: String = null  // ❌ Ошибка компиляции!

    // Nullable тип - может быть null (добавляем ?)
    val nullableName: String? = null
    val anotherName: String? = "Борис"

    println("name = $name")
    println("nullableName = $nullableName")
    println("anotherName = $anotherName")

    val text: String? = "Hello"
    val nullText: String? = null

    // Безопасный вызов - вернёт null если объект null
    println("text?.length = ${text?.length}") // 5
    println("nullText?.length = ${nullText?.length}") // null

    // Цепочка безопасных вызовов
    val upperLength = text?.uppercase()?.length
    println("text?.uppercase()?.length = $upperLength") // 5

    val length1 = text?.length ?: 0 // Если null, вернуть 0
    val length2 = nullText?.length ?: -1 // Если null, вернуть -1

    println("text?.length ?: 0 = $length1") // 5
    println("nullText?.length ?: -1 = $length2") // -1

    // Элвис с throw
    fun getLength(str: String?): Int = str?.length ?: throw IllegalArgumentException("Строка не может быть null")

    println("getLength(\"test\") = ${getLength("test")}") // 4
    // getLength(null)  // Выбросит исключение

    val definitelyNotNull: String? = "Точно не null"

    // !! говорит компилятору: "Я уверен, что это не null"
    val length = definitelyNotNull!!.length
    println("definitelyNotNull!!.length = $length")

    // ⚠️ ОСТОРОЖНО! Если значение null, будет NullPointerException
    // val crash = nullText!!.length  // NPE!

    val obj: Any = "Это строка"
    val obj2: Any = 123

    // Обычное приведение - выбросит исключение если тип неверный
    val str = obj as String
    println("obj as String = $str")

    // Безопасное приведение - вернёт null если тип неверный
    val str2 = obj2 as? String
    println("obj2 as? String = $str2") // null

    val email: String? = "test@example.com"
    val emptyEmail: String? = null

    // let выполнится только если значение не null
    email?.let {
        println("Email: $it")
        println("Email длина: ${it.length}")
    }

    emptyEmail?.let {
        println("Это не выведется")
    }

    val value: String? = "Значение"

    // После проверки компилятор знает, что value не null
    if (value != null) {
        // Здесь value автоматически String (не String?)
        println("Длина: ${value.length}")
    }

    // when с null
    when (value) {
        null -> println("Значение null")
        else -> println("Значение: $value")
    }

    // Список, который не может содержать null
    val names: List<String> = listOf("Анна", "Борис", "Виктор")

    // Список, который может содержать null
    val nullableNames: List<String?> = listOf("Анна", null, "Виктор")

    // Nullable список
    val nullableList: List<String>? = null

    println("names: $names")
    println("nullableNames: $nullableNames")
    println("nullableList: $nullableList")

    // filterNotNull - убирает null из списка
    val filtered = nullableNames.filterNotNull()
    println("После filterNotNull: $filtered")
}
