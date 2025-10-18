package com.skyted.moviesearch.presentation.detail

import com.skyted.moviesearch.domain.model.MovieDetail

/**
 * Immutable state for the detail screen
 */
data class DetailState(
    val movieDetail: MovieDetail? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
