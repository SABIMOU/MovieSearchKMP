package com.skyted.moviesearch.domain.model

/**
 * Domain model representing a movie in search results
 */
data class Movie(
    val imdbId: String,
    val title: String,
    val year: String,
    val posterUrl: String?
)
