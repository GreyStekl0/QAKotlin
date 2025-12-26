package org.example

/**
 * A simple data class
 *
 * @property name the name of the person
 * @property age the age of the person, optional
 */
data class Person(
    val name: String,
    val age: Int? = null,
)

/**
 * Main function to demonstrate
 */
fun main() {
    /**
     * Creating a list of persons and finding the oldest one
     */
    val persons = listOf(Person("Alice", 30), Person("Bob"))
    val oldest = persons.maxByOrNull { it.age ?: 0 }

    println("Oldest person: $oldest")
}
