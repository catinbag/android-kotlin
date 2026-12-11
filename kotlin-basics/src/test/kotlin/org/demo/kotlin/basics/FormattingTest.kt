package org.demo.kotlin.basics

import org.junit.Assert.assertEquals
import org.junit.Test

class FormattingTest {

    @Test
    fun formatMovieBuildsLabel() {
        assertEquals("Радиомаяк (2024)", formatMovie("Радиомаяк", 2024))
    }
}
