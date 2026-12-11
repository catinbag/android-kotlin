package org.demo.kotlin.basics

import org.demo.kotlin.core.data.Movies
import org.demo.kotlin.core.model.Movie

// Slide 7.2: the safe call ?. and the Elvis operator ?: for the full catalog model.
fun displayDescription(movie: Movie): String {
    return movie.description?.trim() ?: "Описание недоступно"
}

/** Result for the results screen and for main(): the real description and the fallback text. */
fun descriptionsDemo(): List<String> = listOf(
    displayDescription(Movies.radioBeacon),
    displayDescription(Movies.emptyHall),
)

fun main() {
    descriptionsDemo().forEach { line -> println(line) }
}
