package org.demo.kotlin.features

import org.demo.kotlin.core.data.Movies
import org.junit.Assert.assertEquals
import org.junit.Test

class MovieExtensionTest {

    @Test
    fun labelBuildsTheSameSignature() {
        assertEquals("Радиомаяк (2024)", Movies.radioBeacon.label())
    }

    @Test
    fun labelWorksOnAnyMovie() {
        assertEquals("Пустой зал (2021)", Movies.emptyHall.label())
    }
}
