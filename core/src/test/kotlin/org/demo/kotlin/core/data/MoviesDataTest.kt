package org.demo.kotlin.core.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MoviesDataTest {

    @Test
    fun catalogKeepsTwentyMoviesWithIdsOneToTwenty() {
        assertEquals((1L..20L).toList(), Movies.sample.map { movie -> movie.id })
    }

    @Test
    fun teachingMoviesHaveIds21To23() {
        assertEquals((21L..23L).toList(), Movies.teaching.map { movie -> movie.id })
    }

    @Test
    fun teachingMoviesKeepTheirTitles() {
        assertEquals("Радиомаяк", Movies.radioBeacon.title)
        assertEquals("Ночной архив", Movies.nightArchive.title)
        assertEquals("Пустой зал", Movies.emptyHall.title)
    }

    @Test
    fun emptyHallDescriptionIsNull() {
        assertNull(Movies.emptyHall.description)
    }

    @Test
    fun findReturnsTeachingMovieById() {
        assertEquals("Радиомаяк", Movies.find(21L).title)
    }

    @Test(expected = NoSuchElementException::class)
    fun findThrowsForUnknownId() {
        Movies.find(999L)
    }
}
