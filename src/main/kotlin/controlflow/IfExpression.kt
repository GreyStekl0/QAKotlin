package controlflow

/**
 * Примеры использования if в Kotlin
 *
 * Особенность: if в Kotlin - это выражение (expression), а не оператор (statement).
 * Это значит, что if всегда возвращает значение.
 */

fun main() {
    val age = 18

    // Простой if
    if (age >= 18) {
        println("Вы совершеннолетний")
    }

    // if-else
    if (age >= 18) {
        println("Доступ разрешён")
    } else {
        println("Доступ запрещён")
    }

    // if-else if-else
    val score = 85
    if (score >= 90) {
        println("Оценка: A")
    } else if (score >= 80) {
        println("Оценка: B")
    } else if (score >= 70) {
        println("Оценка: C")
    } else {
        println("Оценка: D")
    }

    // Присваивание результата if переменной
    val number = 10
    val result = if (number > 0) "положительное" else "неположительное"
    println("Число $number - $result")

    // Многострочные блоки - возвращается последнее значение
    val x = 5
    val description =
        if (x > 0) {
            println("x положительное")
            "положительное" // <-- это значение будет возвращено
        } else {
            println("x неположительное")
            "неположительное" // <-- или это
        }
    println("Описание: $description")

    val num = 15
    val numResult =
        if (num > 0) {
            if (num % 2 == 0) {
                "положительное чётное"
            } else {
                "положительное нечётное"
            }
        } else {
            if (num % 2 == 0) {
                "неположительное чётное"
            } else {
                "неположительное нечётное"
            }
        }
    println("$num - это $numResult число")

    val temperature = 25
    val weather = "sunny"

    // Логические операторы: && (и), || (или), ! (не)
    if (temperature > 20 && weather == "sunny") {
        println("Отличная погода для прогулки!")
    }

    if (temperature < 0 || weather == "rainy") {
        println("Лучше остаться дома")
    }

    if (!(temperature < 10)) {
        println("Не холодно")
    }
}
