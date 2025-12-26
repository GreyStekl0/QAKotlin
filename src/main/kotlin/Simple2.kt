package org.example

fun main() {
    // val - неизменяемая переменная
    val name = "Вадим"
    println("val name = $name")

    // name = "Борис"  // Тут будет ошибка компиляции

    // var - изменяемая переменная
    var age = 25
    println("var age = $age")

    age = 26 // Var можно изменять
    println("После изменения: var age = $age")

    // val не позволяет переприсвоить ссылку, но содержимое объекта можно менять
    val mutableList = mutableListOf(1, 2, 3)
    println("val mutableList = $mutableList")

    mutableList.add(4) //  Меняем содержимое, а не ссылку
    println("После добавления элемента: $mutableList")

    // mutableList = mutableListOf(5, 6, 7)  // Тут будет ошибка компиляции
}
