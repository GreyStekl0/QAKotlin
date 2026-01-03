// Базовые примеры дженериков: функции, классы, ограничения типов.

// Дженерик-функция: принимает и возвращает значение любого типа.
fun <T> identity(value: T): T = value

// Дженерик-класс: коробка для значения любого типа.
class Box<T>(private val value: T) {
    fun get(): T = value
}

// Ограничение типа (upper bound): T должен быть Number или его наследником.
fun <T : Number> sum(a: T, b: T): Double = a.toDouble() + b.toDouble()

fun main() {
    println("== generics basics ==")

    // identity работает для любого типа.
    println(identity(42))
    println(identity("kotlin"))

    // Box хранит значение конкретного типа.
    val box = Box("hello")
    println(box.get())

    // sum работает только с Number.
    println(sum(10, 20))
    println(sum(1.5, 2.5))
}
