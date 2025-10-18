package com.skyted.moviesearch.data.remote.api

import com.skyted.moviesearch.data.remote.JsonParser
import com.skyted.moviesearch.data.remote.NetworkClient
import com.skyted.moviesearch.data.remote.dto.MovieDetailDto
import com.skyted.moviesearch.data.remote.dto.MovieDto
import com.skyted.moviesearch.data.remote.dto.SearchResponse

/**
 * API client for OMDb API - uses mock data for demo
 */
class OmdbApi(
    private val networkClient: NetworkClient,
    private val apiKey: String = "fc07f088"
) {
    
    /**
     * Search for movies by title - returns mock data
     */
    suspend fun searchMovies(query: String): Result<SearchResponse> {
        return try {
            // Use mock network client that returns demo data
            val jsonResponse = networkClient.get("https://www.omdbapi.com/?s=$query&apikey=$apiKey")
            
            if (!JsonParser.isSuccessResponse(jsonResponse)) {
                return Result.failure(Exception("API returned error response"))
            }
            
            val movies = parseSearchResults(jsonResponse)
            val totalResults = JsonParser.extractString(jsonResponse, "totalResults")
            
            Result.success(
                SearchResponse(
                    Search = movies,
                    totalResults = totalResults,
                    Response = "True"
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get detailed information about a movie - returns mock data
     */
    suspend fun getMovieDetail(imdbId: String): Result<MovieDetailDto> {
        return try {
            // Use mock network client
            val jsonResponse = networkClient.get("https://www.omdbapi.com/?i=$imdbId&apikey=$apiKey")
            
            if (!JsonParser.isSuccessResponse(jsonResponse)) {
                return Result.failure(Exception("Movie not found"))
            }
            
            val detail = parseMovieDetail(jsonResponse)
            Result.success(detail)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Parse search results from JSON
     */
    private fun parseSearchResults(json: String): List<MovieDto> {
        val searchArray = JsonParser.extractArray(json, "Search") ?: return emptyList()
        
        return searchArray.mapNotNull { movieJson ->
            try {
                MovieDto(
                    imdbID = JsonParser.extractString(movieJson, "imdbID") ?: return@mapNotNull null,
                    Title = JsonParser.extractString(movieJson, "Title") ?: return@mapNotNull null,
                    Year = JsonParser.extractString(movieJson, "Year") ?: "N/A",
                    Poster = JsonParser.extractString(movieJson, "Poster")?.takeIf { it != "N/A" }
                )
            } catch (e: Exception) {
                null
            }
        }
    }
    
    /**
     * Parse movie detail from JSON
     */
    private fun parseMovieDetail(json: String): MovieDetailDto {
        return MovieDetailDto(
            imdbID = JsonParser.extractString(json, "imdbID") ?: "",
            Title = JsonParser.extractString(json, "Title") ?: "",
            Year = JsonParser.extractString(json, "Year") ?: "N/A",
            Poster = JsonParser.extractString(json, "Poster")?.takeIf { it != "N/A" },
            Plot = JsonParser.extractString(json, "Plot") ?: "No plot available",
            Director = JsonParser.extractString(json, "Director") ?: "Unknown",
            imdbRating = JsonParser.extractString(json, "imdbRating") ?: "N/A",
            Response = "True"
        )
    }
}
