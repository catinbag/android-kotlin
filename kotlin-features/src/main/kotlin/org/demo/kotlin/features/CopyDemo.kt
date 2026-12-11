package org.demo.kotlin.features

import org.demo.kotlin.core.data.Movies

data class CopyDemoResult(
    val original: MovieCardState,
    val updated: MovieCardState,
)

/** Result for the results screen and for main(). copy() makes a shallow copy and does not change the original. */
fun copyDemo(): CopyDemoResult {
    val original = MovieCardState(movie = Movies.radioBeacon)
    val updated = original.copy(isFavorite = true)
    return CopyDemoResult(original, updated)
}

fun main() {
    val result = copyDemo()
    println(result.original.isFavorite)
    println(result.updated.isFavorite)
}
