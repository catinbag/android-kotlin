package org.demo.kotlin.features

import org.demo.kotlin.core.model.Movie

// An extension function: the receiver object gives title and year.
fun Movie.label(): String {
    return "$title ($year)"
}
