package com.solicode.kotlinessentiel.Demo

// FunctionsPlayground.kt

// --- Step Functions ---
fun celsiusToF(c: Double) = c * 9 / 5 + 32

fun greet(name: String, punctuation: String = "!") =
    "Bonjour, ${name.trim()}$punctuation"

fun avg(vararg numbers: Int) = numbers.average()

// Extension function
fun String.sanitized() = trim().replace(Regex("\\s+"), " ")

// Lambdas
val square = { x: Int -> x * x }
val shout: (String) -> String = { it.uppercase() }

// --- FINAL main() ---
fun main() {
    // 1) Expression body
    println(celsiusToF(0.0))        // 32.0
    println(celsiusToF(100.0))      // 212.0

    // 2) Named parameters + default values
    println(greet("Ada"))                          // Bonjour, Ada!
    println(greet(name = "Alan", punctuation = "!!")) // Bonjour, Alan!!

    // 3) Vararg (+ spread operator)
    println(avg(1, 2, 3, 4))        // 2.5
    val arr = intArrayOf(2, 4, 6)
    println(avg(*arr))              // 4.0

    // 4) Lambdas
    println(square(5))              // 25
    println(shout("kotlin"))        // KOTLIN

    // 5) Trailing lambda
    repeat(3) { println("Yo") }     // Yo / Yo / Yo

    // 6) Extension
    println("  Hello   Kotlin  ".sanitized()) // Hello Kotlin
    println("A   B C".sanitized())            // A B C
}
