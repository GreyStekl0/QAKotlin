package org.example.visibility

/**
 * Демонстрация области видимости переменных (scope)
 *
 * Переменная доступна только в том блоке кода, где она объявлена
 */

// Глобальная переменная (top-level) - видна во всём файле
val globalVar = "Я глобальная переменная"

fun main() {
    // Переменная уровня функции - видна во всей функции
    val functionVar = "Я переменная функции"
    println(globalVar)
    println(functionVar)

    val condition = true
    if (condition) {
        val ifBlockVar = "Я переменная внутри if"
        println(ifBlockVar)
        println(functionVar) // ✅ Переменная функции доступна внутри if
    }
    // println(ifBlockVar) // ❌ Ошибка! Переменная не видна за пределами if

    for (i in 1..3) {
        val loopVar = "Итерация $i"
        println(loopVar)
    }
    // println(i)       // ❌ Ошибка! i не видна за пределами цикла
    // println(loopVar) // ❌ Ошибка! loopVar не видна за пределами цикла

    val outerVar = "Внешняя переменная"
    run {
        val innerVar = "Внутренняя переменная"
        println(outerVar) // ✅ Внешняя переменная доступна
        println(innerVar) // ✅ Внутренняя переменная доступна здесь

        run {
            val deepVar = "Глубоко вложенная переменная"
            println(outerVar) // ✅ Доступна
            println(innerVar) // ✅ Доступна
            println(deepVar) // ✅ Доступна
        }
        // println(deepVar) // ❌ Ошибка! Не видна на этом уровне
    }
    // println(innerVar) // ❌ Ошибка! Не видна за пределами блока

    val x = 10
    println("x во внешнем блоке = $x")

    run {
        val x = 20 // Новая переменная x "затеняет" внешнюю
        println("x во внутреннем блоке = $x")
    }

    println("x после блока = $x") // Снова видим внешнюю x

    println("\n--- Лямбда-выражения ---")
    val outsideLambda = "Снаружи лямбды"

    val myLambda: () -> Unit = {
        val insideLambda = "Внутри лямбды"
        println(outsideLambda) // ✅ Внешние переменные доступны в лямбде
        println(insideLambda)
    }

    myLambda()
    // println(insideLambda) // ❌ Ошибка! Не видна за пределами лямбды
}

// Демонстрация области видимости параметров функции
fun demonstrateParameters(param: String) {
    println(param) // ✅ Параметр виден во всей функции

    // val param = "новое значение" // ❌ Ошибка! Нельзя переобъявить параметр
}
