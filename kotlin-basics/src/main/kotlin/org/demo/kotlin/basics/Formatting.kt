package org.demo.kotlin.basics

// Slide 5.2: a function with parameters, a return type and a string template.
fun formatMovie(title: String, year: Int): String {
    return "$title ($year)"
}

/** Result for the results screen and for main(): "Радиомаяк (2024)". */
fun formattingDemo(): String = formatMovie(title, year)

fun main() {
    println(formatMovie("Радиомаяк", 2024))
}
