package org.demo.kotlin.basics

// Slide 5.1: declarations. val is read-only, var allows reassignment, the type of title is inferred.
val title = "Радиомаяк"
val year: Int = 2024
var minYear = 2018

/** Result for the results screen and for main(). */
fun declarationsDemo(): List<String> {
    // Reset first so the screen shows the same sequence on every call.
    minYear = 2018
    val initial = minYear.toString()
    minYear = 2020
    return listOf(title, year.toString(), initial, minYear.toString())
}

fun main() {
    declarationsDemo().forEach { line -> println(line) }
}
