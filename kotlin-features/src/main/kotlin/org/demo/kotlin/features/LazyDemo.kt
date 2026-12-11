package org.demo.kotlin.features

import org.demo.kotlin.core.model.Genre
import org.demo.kotlin.core.model.Movie

// Slide 9.2: by lazy delegates the property read to lazy.
// The initializer runs on the first read of this owner; each new owner gets a new lazy delegate.
class LazyDemoOwner(private val onCreated: () -> Unit = {}) {

    val movie: Movie by lazy {
        onCreated()
        createDemoMovie()
    }
}

/** A small object for the demo: no network, no heavy work, no Android access. */
fun createDemoMovie(): Movie = Movie(
    id = 100,
    title = "Учебный фильм",
    year = 2026,
    genre = Genre.DRAMA,
    rating = 0.0,
)
