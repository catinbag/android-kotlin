package org.demo.kotlin.compose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.demo.kotlin.basics.recentMovies
import org.demo.kotlin.core.data.InMemoryMovieRepository
import org.demo.kotlin.core.data.MovieRepository
import org.demo.kotlin.core.data.Movies
import org.demo.kotlin.core.model.Movie

/**
 * Shared ViewModel of the whole Activity.
 * It keeps favorite ids and the year threshold across navigation and rotation within the process.
 * Favorites reset when the process terminates; rememberSaveable is not a database.
 */
class MoviesViewModel : ViewModel() {

    private val repository: MovieRepository = InMemoryMovieRepository(Movies.all)

    val allMovies: List<Movie> = repository.getAll()

    /** null shows all movies; 2018 and 2020 are the teaching thresholds. */
    var minYear by mutableStateOf<Int?>(null)
        private set

    /** A new observable set is published on every change; a plain MutableSet would not be observed. */
    var favoriteIds by mutableStateOf<Set<Long>>(emptySet())
        private set

    val catalogMovies: List<Movie>
        get() {
            val threshold = minYear ?: return allMovies
            return recentMovies(allMovies, threshold)
        }

    val favoriteMovies: List<Movie>
        get() = allMovies.filter { movie -> movie.id in favoriteIds }

    fun setYearThreshold(value: Int?) {
        minYear = value
    }

    fun toggleFavorite(id: Long) {
        favoriteIds = if (id in favoriteIds) favoriteIds - id else favoriteIds + id
    }

    /** Returns null for an unknown id: the details screen shows "Фильм не найден". */
    fun findById(id: Long): Movie? = try {
        repository.getById(id)
    } catch (e: NoSuchElementException) {
        null
    }
}
