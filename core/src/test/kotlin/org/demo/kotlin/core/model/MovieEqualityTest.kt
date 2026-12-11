package org.demo.kotlin.core.model

import org.demo.fragments.core.model.Genre as JavaGenre
import org.demo.fragments.core.model.Movie as JavaMovie
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Acceptance K6: Java compares by id, the Kotlin data class compares its constructor properties. */
class MovieEqualityTest {

    @Test
    fun kotlinMovieWithEqualPropertiesIsEqual() {
        val first = Movie(1, "Радиомаяк", 2024, Genre.DRAMA, 7.5)
        val second = Movie(1, "Радиомаяк", 2024, Genre.DRAMA, 7.5)
        assertTrue(first == second)
    }

    @Test
    fun kotlinMovieWithDifferentTitleIsNotEqual() {
        val first = Movie(1, "Радиомаяк", 2024, Genre.DRAMA, 7.5)
        val second = Movie(1, "Другой фильм", 2024, Genre.DRAMA, 7.5)
        assertFalse(first == second)
    }

    @Test
    fun javaMovieComparesById() {
        val first = JavaMovie(1, "Радиомаяк", 2024, JavaGenre.DRAMA, 0.0, null)
        val second = JavaMovie(1, "Другой фильм", 2024, JavaGenre.DRAMA, 0.0, null)
        assertTrue(first == second)
    }

    @Test
    fun javaMovieWithDifferentIdIsNotEqual() {
        val first = JavaMovie(1, "Радиомаяк", 2024, JavaGenre.DRAMA, 0.0, null)
        val second = JavaMovie(2, "Радиомаяк", 2024, JavaGenre.DRAMA, 0.0, null)
        assertFalse(first == second)
    }
}
