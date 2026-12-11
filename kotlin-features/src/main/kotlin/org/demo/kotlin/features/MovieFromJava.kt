package org.demo.kotlin.features

import org.demo.fragments.core.model.Genre
import org.demo.fragments.core.model.Movie

// Reserve 6.R: Kotlin reads a Java object through property syntax or the getter.
// The Java classes are local copies in core, in their original package.
fun javaMovieDemo(): List<String> {
    val movie = Movie(1L, "Радиомаяк", 2024, Genre.DRAMA, 0.0, "Лена восстанавливает сигнал.")
    return listOf(movie.title, movie.getTitle())
}

fun main() {
    javaMovieDemo().forEach { line -> println(line) }
}
