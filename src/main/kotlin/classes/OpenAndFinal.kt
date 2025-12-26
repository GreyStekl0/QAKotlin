package org.example.classes

/**
 * Демонстрация модификаторов open и final в Kotlin
 *
 * В Kotlin все классы и методы по умолчанию final (нельзя наследовать/переопределять)
 * Чтобы разрешить наследование, нужно использовать модификатор open
 */

// Этот класс нельзя наследовать (final по умолчанию)
class FinalClass {
    val name = "Я final класс"

    fun doSomething() {
        println("Метод final класса")
    }
}

// class ChildOfFinal : FinalClass() // ❌ Ошибка! Нельзя наследовать от final класса

// Этот класс можно наследовать
open class OpenClass {
    // open свойство - можно переопределить
    open val description = "Базовый класс"

    // final свойство (по умолчанию) - нельзя переопределить
    val id = 100

    // open метод - можно переопределить
    open fun greet() {
        println("Привет из OpenClass!")
    }

    // final метод (по умолчанию) - нельзя переопределить
    fun finalMethod() {
        println("Этот метод нельзя переопределить")
    }
}

// Наследник OpenClass
class ChildClass : OpenClass() {
    // Переопределяем open свойство
    override val description = "Дочерний класс"

    // override val id = 200 // ❌ Ошибка! id не open

    // Переопределяем open метод
    override fun greet() {
        println("Привет из ChildClass!")
        super.greet() // Вызов метода родителя
    }

    // override fun finalMethod() {} // ❌ Ошибка! finalMethod не open
}

open class GrandParent {
    open fun action() {
        println("GrandParent action")
    }
}

open class Parent : GrandParent() {
    // final override - переопределяем, но запрещаем дальнейшее переопределение
    final override fun action() {
        println("Parent action (final)")
    }
}

class Child : Parent() {
    // override fun action() {} // ❌ Ошибка! action помечен как final в Parent
}

// abstract класс автоматически open
abstract class AbstractShape {
    // abstract свойство - ОБЯЗАТЕЛЬНО переопределить
    abstract val area: Double

    // abstract метод - ОБЯЗАТЕЛЬНО переопределить
    abstract fun draw()

    // Обычный метод (final по умолчанию)
    fun describe() {
        println("Это фигура с площадью $area")
    }

    // open метод - можно переопределить, но не обязательно
    open fun color(): String = "Без цвета"
}

class Circle(
    val radius: Double,
) : AbstractShape() {
    override val area: Double
        get() = Math.PI * radius * radius

    override fun draw() {
        println("Рисую круг с радиусом $radius")
    }

    override fun color(): String = "Красный"
}

fun main() {
    val finalObj = FinalClass()
    println(finalObj.name)
    finalObj.doSomething()

    val parent = OpenClass()
    val child = ChildClass()

    println("Parent description: ${parent.description}")
    println("Child description: ${child.description}")

    parent.greet()
    child.greet()

    val circle = Circle(5.0)
    circle.draw()
    circle.describe()
    println("Цвет: ${circle.color()}")
}
