package com.skyted.moviesearch.domain.usecase

import com.skyted.moviesearch.data.repository.MovieRepository
import com.skyted.moviesearch.domain.model.Movie

/**
 * Use case for searching movies
 * Encapsulates business logic for movie search
 */
class SearchMoviesUseCase(
    private val repository: MovieRepository
) {
    /**
     * Execute search for movies
     * @param query Search query (minimum 3 characters)
     * @return Result with list of movies or error
     */
    suspend operator fun invoke(query: String): Result<List<Movie>> {
        // Business rule: query must be at least 3 characters
        if (query.trim().length < 3) {
            return Result.failure(
                IllegalArgumentException("Search query must be at least 3 characters")
            )
        }
        
        return repository.searchMovies(query.trim())
    }
}
