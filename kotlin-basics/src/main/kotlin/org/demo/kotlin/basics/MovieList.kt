package org.demo.kotlin.basics

import org.demo.kotlin.core.data.Movies
import org.demo.kotlin.core.model.Movie

// Two ready inputs for the results screen: three movies, then two movies.
val firstList: List<Movie> = listOf(Movies.radioBeacon, Movies.nightArchive, Movies.emptyHall)
val secondList: List<Movie> = listOf(Movies.nightArchive, Movies.emptyHall)

// Slide 8.1: filter keeps the movies with a true predicate.
fun recentMovies(movies: List<Movie>, minYear: Int): List<Movie> =
    movies.filter { movie -> movie.year >= minYear }

// Slide 8.2: map builds one label per movie.
fun movieLabels(movies: List<Movie>): List<String> =
    movies.map { movie -> formatMovie(movie.title, movie.year) }

data class MovieListResult(
    val titles: List<String>,
    val labels: List<String>,
)

/** Result for the results screen and for main(). */
fun movieListDemo(movies: List<Movie>, minYear: Int): MovieListResult {
    val recent = recentMovies(movies, minYear)
    val titles = recent.map { movie -> movie.title }
    return MovieListResult(titles, movieLabels(recent))
}

fun main() {
    val result = movieListDemo(firstList, 2020)
    println(result.titles)
    println(result.labels)
}
