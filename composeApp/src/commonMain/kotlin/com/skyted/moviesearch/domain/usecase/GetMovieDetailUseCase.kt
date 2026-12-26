package com.skyted.moviesearch.domain.usecase

import com.skyted.moviesearch.data.repository.MovieRepository
import com.skyted.moviesearch.domain.model.MovieDetail

/**
 * Use case for getting movie details
 * Encapsulates business logic for fetching movie information
 */
class GetMovieDetailUseCase(
    private val repository: MovieRepository
) {
    /**
     * Execute get movie detail
     * @param imdbId IMDb ID of the movie
     * @return Result with movie detail or error
     */
    suspend operator fun invoke(imdbId: String): Result<MovieDetail> {
        if (imdbId.isBlank()) {
            return Result.failure(
                IllegalArgumentException("IMDb ID cannot be empty")
            )
        }
        
        return repository.getMovieDetail(imdbId)
    }
}
