package org.demo.kotlin.basics.required

// Slide 7.1: the required-description teaching type, kept in a separate package.
// The compiler rejects a call without description. This type is not the catalog Movie.
data class BasicMovie(
    val title: String,
    val year: Int,
    val description: String,
)

/** Result for the results screen and for main(). */
fun requiredBasicMovieDemo(): List<String> {
    val movie = BasicMovie(
        title = "Радиомаяк",
        year = 2024,
        description = "Лена восстанавливает сигнал.",
    )
    return listOf(movie.title, movie.year.toString())
}

fun main() {
    requiredBasicMovieDemo().forEach { line -> println(line) }
}
