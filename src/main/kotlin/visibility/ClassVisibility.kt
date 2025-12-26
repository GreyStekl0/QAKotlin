package org.example.visibility

/**
 * Модификаторы видимости в классах
 */

open class Animal(
    val name: String,
) {
    // public - доступно везде (по умолчанию)
    val species = "Animal"

    // private - доступно только внутри этого класса
    private val secretId = 12345

    // protected - доступно в этом классе и наследниках
    protected val internalCode = "ANIMAL_001"

    // internal - доступно в пределах модуля
    internal val moduleInfo = "Module: example"

    // public метод
    fun introduce() {
        println("Привет, я $name!")
        // Внутри класса доступны все члены
        println("Мой секретный ID: $secretId")
    }

    // private метод
    private fun secretMethod() {
        println("Это секретный метод")
    }

    // protected метод
    protected fun protectedMethod() {
        println("Это protected метод, код: $internalCode")
    }

    fun callSecretMethod() {
        secretMethod() // Можем вызвать private метод внутри класса
    }
}

// Наследник класса Animal
class Dog(
    name: String,
    val breed: String,
) : Animal(name) {
    fun showInfo() {
        // ✅ Доступно: public члены
        println("Имя: $name")
        println("Вид: $species")

        // ✅ Доступно: protected члены (мы наследник)
        println("Внутренний код: $internalCode")
        protectedMethod()

        // ✅ Доступно: internal члены (мы в том же модуле)
        println("Инфо модуля: $moduleInfo")

        // ❌ НЕ доступно: private члены
        // println(secretId)  // Ошибка компиляции!
        // secretMethod()     // Ошибка компиляции!
    }
}

fun main() {
    val animal = Animal("Барсик")

    // ✅ Доступно извне: public члены
    println(animal.name)
    println(animal.species)
    animal.introduce()

    // ❌ НЕ доступно извне:
    // println(animal.secretId)      // private - ошибка!
    // println(animal.internalCode)  // protected - ошибка!
    // animal.secretMethod()         // private - ошибка!
    // animal.protectedMethod()      // protected - ошибка!

    val dog = Dog("Шарик", "Лабрадор")
    dog.showInfo()
}
