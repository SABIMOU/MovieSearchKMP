package com.skyted.moviesearch.domain.model

/**
 * Domain model representing detailed movie information
 */
data class MovieDetail(
    val imdbId: String,
    val title: String,
    val year: String,
    val posterUrl: String?,
    val plot: String,
    val director: String,
    val imdbRating: String
)
