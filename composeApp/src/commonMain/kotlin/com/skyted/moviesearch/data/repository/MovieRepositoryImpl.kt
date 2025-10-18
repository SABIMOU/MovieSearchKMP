package com.skyted.moviesearch.data.repository

import com.skyted.moviesearch.data.remote.api.OmdbApi
import com.skyted.moviesearch.data.remote.dto.MovieDetailDto
import com.skyted.moviesearch.data.remote.dto.MovieDto
import com.skyted.moviesearch.domain.model.Movie
import com.skyted.moviesearch.domain.model.MovieDetail

/**
 * Implementation of MovieRepository
 * Handles data mapping between DTOs and domain models
 */
class MovieRepositoryImpl(
    private val api: OmdbApi
) : MovieRepository {
    
    override suspend fun searchMovies(query: String): Result<List<Movie>> {
        return try {
            val result = api.searchMovies(query)
            result.map { response ->
                response.Search?.map { it.toDomainModel() }?.also { movies ->
    val duplicates = movies.groupBy { it.imdbId }
        .filter { it.value.size > 1 }
    if (duplicates.isNotEmpty()) {
        println("WARNING: Found duplicate movies: ${duplicates.keys}")
    }
} ?: emptyList()
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getMovieDetail(imdbId: String): Result<MovieDetail> {
        return try {
            val result = api.getMovieDetail(imdbId)
            result.map { it.toDomainModel() }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Map MovieDto to domain Movie model
     */
    private fun MovieDto.toDomainModel(): Movie {
        return Movie(
            imdbId = this.imdbID,
            title = this.Title,
            year = this.Year,
            posterUrl = this.Poster
        )
    }
    
    /**
     * Map MovieDetailDto to domain MovieDetail model
     */
    private fun MovieDetailDto.toDomainModel(): MovieDetail {
        return MovieDetail(
            imdbId = this.imdbID,
            title = this.Title,
            year = this.Year,
            posterUrl = this.Poster,
            plot = this.Plot,
            director = this.Director,
            imdbRating = this.imdbRating
        )
    }
}

