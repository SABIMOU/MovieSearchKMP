package com.skyted.moviesearch.data.remote.dto

/**
 * DTO representing the API response for movie search
 */
data class SearchResponse(
    val Search: List<MovieDto>?,
    val totalResults: String?,
    val Response: String
)
