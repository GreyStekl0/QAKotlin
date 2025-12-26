package org.example.types

/**
 * Демонстрация системы типов в Kotlin
 *
 * Kotlin - статически типизированный язык с выводом типов
 */

fun main() {
    // Числовые типы
    val byte: Byte = 127 // 8 бит, -128..127
    val short: Short = 32767 // 16 бит
    val int: Int = 2147483647 // 32 бит
    val long: Long = 9223372036854775807L // 64 бит

    val float: Float = 3.14f // 32 бит
    val double: Double = 3.14159265358979 // 64 бит

    println("Byte: $byte")
    println("Int: $int")
    println("Long: $long")
    println("Double: $double")

    // Логический тип
    val boolean: Boolean = true

    // Символьный тип
    val char: Char = 'A'

    // Строковый тип
    val string: String = "Привет"

    println("Boolean: $boolean")
    println("Char: $char")
    println("String: $string")

    // Компилятор сам определяет тип
    val inferredInt = 42 // Int
    val inferredDouble = 3.14 // Double
    val inferredString = "Hello" // String
    val inferredBoolean = true // Boolean

    println("inferredInt тип: ${inferredInt::class.simpleName}")
    println("inferredDouble тип: ${inferredDouble::class.simpleName}")
    println("inferredString тип: ${inferredString::class.simpleName}")

    val intValue = 42
    val longValue = intValue.toLong()
    val doubleValue = intValue.toDouble()
    val stringValue = intValue.toString()

    println("Int -> Long: $longValue")
    println("Int -> Double: $doubleValue")
    println("Int -> String: $stringValue")

    // Строка в число
    val strNumber = "123"
    val parsedInt = strNumber.toInt()
    val parsedIntOrNull = "abc".toIntOrNull() // Безопасный парсинг

    println("String -> Int: $parsedInt")
    println("\"abc\".toIntOrNull(): $parsedIntOrNull")

    val obj: Any = "Это строка"

    if (obj is String) {
        // Smart cast - obj автоматически приведён к String
        println("obj это String, длина: ${obj.length}")
    }

    // when с проверкой типа
    fun describe(obj: Any): String =
        when (obj) {
            is Int -> "Целое число: $obj"
            is String -> "Строка длиной ${obj.length}"
            is Boolean -> "Логическое значение: $obj"
            is List<*> -> "Список из ${obj.size} элементов"
            else -> "Неизвестный тип"
        }

    println(describe(42))
    println(describe("Hello"))
    println(describe(true))
    println(describe(listOf(1, 2, 3)))

    val anyValue: Any = "Текст"

    // Небезопасное приведение
    val strValue = anyValue as String
    println("as String: $strValue")

    // Безопасное приведение (вернёт null при ошибке)
    val intOrNull = anyValue as? Int
    println("as? Int: $intOrNull")

    // Массив объектов
    val array = arrayOf(1, 2, 3, 4, 5)
    println("Array: ${array.contentToString()}")

    // Примитивные массивы (без boxing)
    val intArray = intArrayOf(1, 2, 3)
    val doubleArray = doubleArrayOf(1.0, 2.0, 3.0)

    println("IntArray: ${intArray.contentToString()}")
    println("DoubleArray: ${doubleArray.contentToString()}")

    // обобщенные типы, подробнее расмотрим позже
    val intList: List<Int> = listOf(1, 2, 3)
    val stringList: List<String> = listOf("a", "b", "c")
    val mixedMap: Map<String, Any> = mapOf("name" to "Alex", "age" to 25)

    println("List<Int>: $intList")
    println("List<String>: $stringList")
    println("Map<String, Any>: $mixedMap")
}
