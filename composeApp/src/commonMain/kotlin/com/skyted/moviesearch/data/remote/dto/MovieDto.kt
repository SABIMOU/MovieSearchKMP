package com.skyted.moviesearch.data.remote.dto

/**
 * DTO representing a movie item from the API search response
 */
data class MovieDto(
    val imdbID: String,
    val Title: String,
    val Year: String,
    val Poster: String?
)
