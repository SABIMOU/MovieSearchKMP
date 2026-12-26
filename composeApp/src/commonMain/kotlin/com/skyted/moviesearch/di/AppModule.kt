package com.skyted.moviesearch.di

import com.skyted.moviesearch.data.remote.PlatformNetworkClient
import com.skyted.moviesearch.data.remote.api.OmdbApi
import com.skyted.moviesearch.data.repository.MovieRepository
import com.skyted.moviesearch.data.repository.MovieRepositoryImpl
import com.skyted.moviesearch.domain.usecase.GetMovieDetailUseCase
import com.skyted.moviesearch.domain.usecase.SearchMoviesUseCase

/**
 * Injection de dépendances manuelle.
 *
 * La clé OMDb est fournie par chaque application : elle n'est jamais dans le code source.
 */
class AppModule(omdbApiKey: String) {

    private val movieRepository: MovieRepository =
        MovieRepositoryImpl(OmdbApi(PlatformNetworkClient(), omdbApiKey))

    val searchMoviesUseCase = SearchMoviesUseCase(movieRepository)
    val getMovieDetailUseCase = GetMovieDetailUseCase(movieRepository)
}
