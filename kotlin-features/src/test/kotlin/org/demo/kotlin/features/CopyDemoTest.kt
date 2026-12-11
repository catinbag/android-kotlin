package org.demo.kotlin.features

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

/** Acceptance K6: copy() creates a new state; the original stays unchanged; the copy is shallow. */
class CopyDemoTest {

    @Test
    fun copyKeepsTheOriginalUnchanged() {
        val result = copyDemo()
        assertEquals(false, result.original.isFavorite)
        assertEquals(true, result.updated.isFavorite)
    }

    @Test
    fun copyIsShallowAndKeepsTheSameMovie() {
        val result = copyDemo()
        assertSame(result.original.movie, result.updated.movie)
    }
}
