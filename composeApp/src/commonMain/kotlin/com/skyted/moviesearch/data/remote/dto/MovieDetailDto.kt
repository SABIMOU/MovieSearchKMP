package com.skyted.moviesearch.data.remote.dto

/**
 * DTO representing the API response for movie details
 */
data class MovieDetailDto(
    val imdbID: String,
    val Title: String,
    val Year: String,
    val Poster: String?,
    val Plot: String,
    val Director: String,
    val imdbRating: String,
    val Response: String
)
