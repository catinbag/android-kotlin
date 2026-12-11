package org.demo.kotlin.core.model

/**
 * Kotlin movie model of the catalog.
 * A data class compares all constructor properties, unlike the Java Movie which compares only id.
 * Lookup, selection, favorites and list keys still use id.
 */
data class Movie(
    val id: Long,
    val title: String,
    val year: Int,
    val genre: Genre,
    val rating: Double,
    val description: String? = null,
)
