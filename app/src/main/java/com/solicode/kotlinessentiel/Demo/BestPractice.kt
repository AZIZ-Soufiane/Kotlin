package com.solicode.kotlinessentiel.Demo

// Step 1: Person class
class Person(val name: String, val age: Int) {
    fun isAdult() = age >= 18
}

// Step 2: Simple functions
fun greet(name: String) = println("Hello, $name")

fun checkAge(age: Int) =
    if (age >= 18) "Adult" else "Minor"

// Step 3: Data class Counter
data class Counter(val count: Int = 0) {
    fun increment() = copy(count = count + 1)
}

// Main program to test everything
fun main() {
    val person = Person("Soufiane", 21)
    greet(person.name)
    println("${person.name} is an ${checkAge(person.age)}")
    println("Is adult? ${person.isAdult()}")

    val counter1 = Counter()
    val counter2 = counter1.increment()
    println(counter1)
    println(counter2)
}
