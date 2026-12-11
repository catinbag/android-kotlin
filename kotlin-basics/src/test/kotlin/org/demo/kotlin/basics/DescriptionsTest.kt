package org.demo.kotlin.basics

import org.demo.kotlin.core.data.Movies
import org.junit.Assert.assertEquals
import org.junit.Test

/** Acceptance K3: the real description and the fallback text for a null description. */
class DescriptionsTest {

    @Test
    fun radioBeaconShowsItsDescription() {
        assertEquals(Movies.radioBeacon.description, displayDescription(Movies.radioBeacon))
    }

    @Test
    fun emptyHallShowsFallbackText() {
        assertEquals("Описание недоступно", displayDescription(Movies.emptyHall))
    }
}
