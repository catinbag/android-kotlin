package org.demo.kotlin.features

import org.demo.kotlin.core.model.Movie

// Slide 9.1: an extension function. The receiver object gives title and year.
fun Movie.label(): String {
    return "$title ($year)"
}
