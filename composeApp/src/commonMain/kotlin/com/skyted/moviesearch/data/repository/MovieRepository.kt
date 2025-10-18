package com.skyted.moviesearch.data.repository

import com.skyted.moviesearch.domain.model.Movie
import com.skyted.moviesearch.domain.model.MovieDetail

/**
 * Repository interface for movie data operations
 * Follows the repository pattern for data abstraction
 */
interface MovieRepository {
    /**
     * Search for movies by title
     */
    suspend fun searchMovies(query: String): Result<List<Movie>>
    
    /**
     * Get detailed information about a specific movie
     */
    suspend fun getMovieDetail(imdbId: String): Result<MovieDetail>
}
