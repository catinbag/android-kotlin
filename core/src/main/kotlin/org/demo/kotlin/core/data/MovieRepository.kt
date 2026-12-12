package org.demo.kotlin.core.data

import org.demo.kotlin.core.model.Movie

/** Simple repository contract, the Kotlin counterpart of the Java interface of the earlier demos. */
interface MovieRepository {

    /** Returns a copy. Later changes of the repository do not change it. */
    fun getAll(): List<Movie>

    /** @throws NoSuchElementException if there is no movie with this id */
    fun getById(id: Long): Movie
}

/** In-memory repository over an immutable local list. */
class InMemoryMovieRepository(initial: List<Movie>) : MovieRepository {

    private val movies: List<Movie> = initial.toList()

    override fun getAll(): List<Movie> = movies

    override fun getById(id: Long): Movie = movies.first { movie -> movie.id == id }
}
