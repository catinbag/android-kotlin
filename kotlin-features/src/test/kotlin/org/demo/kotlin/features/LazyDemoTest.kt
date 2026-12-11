package org.demo.kotlin.features

import org.junit.Assert.assertEquals
import org.junit.Test

/** Acceptance K7: one creation per owner; a new owner creates a new object. */
class LazyDemoTest {

    @Test
    fun twoReadsCreateTheMovieOnce() {
        val creations = mutableListOf<String>()
        val owner = LazyDemoOwner { creations.add("created") }

        owner.movie
        owner.movie

        assertEquals(1, creations.size)
    }

    @Test
    fun newOwnerCreatesANewObject() {
        val creations = mutableListOf<String>()
        val first = LazyDemoOwner { creations.add("created") }
        first.movie

        val second = LazyDemoOwner { creations.add("created") }
        second.movie

        assertEquals(2, creations.size)
    }
}
