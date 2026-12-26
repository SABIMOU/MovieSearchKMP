package com.skyted.moviesearch.data.repository

import com.skyted.moviesearch.domain.model.Movie
import com.skyted.moviesearch.domain.model.MovieDetail

/**
 * Fake repository implementation for testing
 */
class FakeMovieRepository : MovieRepository {
    
    var shouldReturnError = false
    var moviesResult: List<Movie> = emptyList()
    var movieDetailResult: MovieDetail? = null
    
    override suspend fun searchMovies(query: String): Result<List<Movie>> {
        return if (shouldReturnError) {
            Result.failure(Exception("Network error"))
        } else {
            Result.success(moviesResult)
        }
    }
    
    override suspend fun getMovieDetail(imdbId: String): Result<MovieDetail> {
        return if (shouldReturnError) {
            Result.failure(Exception("Network error"))
        } else {
            movieDetailResult?.let { Result.success(it) }
                ?: Result.failure(Exception("Movie not found"))
        }
    }
}
