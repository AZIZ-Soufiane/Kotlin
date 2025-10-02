package com.solicode.kotlinessentiel.Demo

fun main() {
    val name = "Soufiane"
    var age = 19
    age = 21

    println(" Heloo, my name is $name and I am $age years old.")

    val level = 15
    println("Level: ${levelLabel(level)}")

    val n = 5
    println("The sum from 0 to $n is ${sum0to(n)}")
}


fun levelLabel(count: Int): String = when {
    count < 0 -> "Invalid"
    count == 0 -> "Beginner"
    count in 1..9 -> "Low level"
    count in 10..99 -> "Medium level"
    else -> "High level"

}


fun sum0to(n: Int): Int {
    require(n >= 0)
    var s = 0
    for (i in 0..n) {
        s += i
    }
    return s
}