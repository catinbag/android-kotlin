package org.demo.kotlin.basics

// Slide 7.1: the nullable teaching type. description may be absent and defaults to null.
data class BasicMovie(
    val title: String,
    val year: Int,
    val description: String? = null,
)

/** Result for the results screen and for main(). */
fun basicMovieDemo(): List<String> {
    val movie = BasicMovie(
        title = "Радиомаяк",
        year = 2024,
        description = "Лена восстанавливает сигнал.",
    )
    return listOf(movie.title, movie.year.toString())
}

fun main() {
    basicMovieDemo().forEach { line -> println(line) }
}
