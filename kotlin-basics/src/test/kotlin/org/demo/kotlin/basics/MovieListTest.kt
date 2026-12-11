package org.demo.kotlin.basics

import org.junit.Assert.assertEquals
import org.junit.Test

/** Acceptance K4 and K5: the year threshold keeps the expected movies and labels in order. */
class MovieListTest {

    @Test
    fun threshold2020KeepsRadioBeaconAndEmptyHall() {
        val result = movieListDemo(firstList, 2020)
        assertEquals(listOf("Радиомаяк", "Пустой зал"), result.titles)
        assertEquals(listOf("Радиомаяк (2024)", "Пустой зал (2021)"), result.labels)
    }

    @Test
    fun threshold2018KeepsAllThreeMovies() {
        val result = movieListDemo(firstList, 2018)
        assertEquals(listOf("Радиомаяк", "Ночной архив", "Пустой зал"), result.titles)
    }

    @Test
    fun secondListKeepsOnlyEmptyHall() {
        val result = movieListDemo(secondList, 2020)
        assertEquals(listOf("Пустой зал"), result.titles)
        assertEquals(listOf("Пустой зал (2021)"), result.labels)
    }
}
