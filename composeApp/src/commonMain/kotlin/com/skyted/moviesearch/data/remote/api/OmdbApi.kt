package com.skyted.moviesearch.data.remote.api

import com.skyted.moviesearch.data.remote.JsonParser
import com.skyted.moviesearch.data.remote.NetworkClient
import com.skyted.moviesearch.data.remote.dto.MovieDetailDto
import com.skyted.moviesearch.data.remote.dto.MovieDto
import com.skyted.moviesearch.data.remote.dto.SearchResponse
import com.skyted.moviesearch.data.remote.encodeUrlParameter
import kotlin.coroutines.cancellation.CancellationException

/** Accès à l'API OMDb. */
class OmdbApi(
    private val networkClient: NetworkClient,
    private val apiKey: String
) {

    suspend fun searchMovies(query: String): Result<SearchResponse> = request("s", query) { json ->
        SearchResponse(
            Search = (json["Search"] as? List<*>).orEmpty().mapNotNull(::toMovie),
            totalResults = json.text("totalResults"),
            Response = "True"
        )
    }

    suspend fun getMovieDetail(imdbId: String): Result<MovieDetailDto> = request("i", imdbId) { json ->
        MovieDetailDto(
            imdbID = json.text("imdbID") ?: imdbId,
            Title = json.text("Title") ?: "",
            Year = json.text("Year") ?: "N/A",
            Poster = json.text("Poster"),
            Plot = json.text("Plot") ?: "No plot available",
            Director = json.text("Director") ?: "Unknown",
            imdbRating = json.text("imdbRating") ?: "N/A",
            Response = "True"
        )
    }

    private suspend fun <T> request(
        parameter: String,
        value: String,
        convert: (Map<String, Any?>) -> T
    ): Result<T> {
        if (apiKey.isBlank()) {
            return Result.failure(IllegalStateException("OMDb API key is missing (see README)"))
        }
        return try {
            val body = networkClient.get(
                "https://www.omdbapi.com/?$parameter=${encodeUrlParameter(value)}&apikey=$apiKey"
            )
            val json = JsonParser.parseObject(body)
            if (json["Response"] == "True") {
                Result.success(convert(json))
            } else {
                Result.failure(Exception(json.text("Error") ?: "OMDb returned an error"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun toMovie(item: Any?): MovieDto? {
        val json = item as? Map<*, *> ?: return null
        return MovieDto(
            imdbID = json.text("imdbID") ?: return null,
            Title = json.text("Title") ?: return null,
            Year = json.text("Year") ?: "N/A",
            Poster = json.text("Poster")
        )
    }

    /** OMDb écrit "N/A" quand une information manque. */
    private fun Map<*, *>.text(key: String): String? = (this[key] as? String)?.takeIf { it != "N/A" }
}
