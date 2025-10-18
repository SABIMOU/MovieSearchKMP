package com.skyted.moviesearch.presentation.search

import com.skyted.moviesearch.domain.model.Movie

/**
 * Immutable state for the search screen
 * Follows unidirectional data flow pattern
 */
data class SearchState(
    val searchQuery: String = "",
    val movies: List<Movie> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val hasSearched: Boolean = false
)
