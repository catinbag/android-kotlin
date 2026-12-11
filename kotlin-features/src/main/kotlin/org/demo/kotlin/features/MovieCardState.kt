package org.demo.kotlin.features

import org.demo.kotlin.core.model.Movie

// Slide 9.1: the card state prepares the Compose screen state.
data class MovieCardState(
    val movie: Movie,
    val isFavorite: Boolean = false,
)
