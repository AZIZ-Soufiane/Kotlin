package com.solicode.kotlinessentiel.Demo

//  greet ---
fun greet(input: String?): String =
    input
        ?.trim()
        ?.takeIf { it.isNotEmpty() }
        ?.let { "Bonjour, $it !" }
        ?: ""

//  parseCount ---
fun parseCount(input: String?): Int =
    input
        ?.trim()
        ?.toIntOrNull()
        ?.coerceAtLeast(0)
        ?: 0

//  safeAt ---
fun safeAt(xs: List<Int>, index: Int): Int =
    xs.getOrNull(index) ?: -1

//  parseAnyToNonNegativeInt + pipeline ---
fun parseAnyToNonNegativeInt(x: Any?): Int =
    (x as? String)?.toIntOrNull()?.coerceAtLeast(0) ?: 0

fun pipeline(name: String?, countText: String?): String =
    "${greet(name)}#${parseCount(countText)}"

//  Alternatives to !! ---
fun lengthOrZero(s: String?): Int = s?.length ?: 0

fun nonNullOrFail(s: String?): String =
    requireNotNull(s) { "Valeur requise non fournie" }

//  main() ---
fun main() {
    println("=== DEMO Null-safety ===")

    // Step 2 — greet
    println(greet(null))        // ""
    println(greet("  "))        // ""
    println(greet("  Ada "))    // Bonjour, Ada !

    // Step 3 — parseCount
    println(parseCount(null))   // 0
    println(parseCount(" -5 ")) // 0
    println(parseCount(" 12 ")) // 12

    // Step 4 — safeAt
    println(safeAt(listOf(10, 20), 1))  // 20
    println(safeAt(listOf(10, 20), 9))  // -1

    // Step 5 — safe cast + composition
    println(parseAnyToNonNegativeInt("42"))   // 42
    println(parseAnyToNonNegativeInt("x"))    // 0
    println(parseAnyToNonNegativeInt(null))   // 0
    println(pipeline(" Ada ", " 12 "))        // Bonjour, Ada !#12

    // Step 6 — alternatives to !!
    println(lengthOrZero(null))     // 0
    println(lengthOrZero("Kotlin")) // 6
    println(nonNullOrFail("OK"))    // OK
}
