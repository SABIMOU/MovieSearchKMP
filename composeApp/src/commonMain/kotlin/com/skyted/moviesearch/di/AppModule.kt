package com.skyted.moviesearch.di

import com.skyted.moviesearch.data.remote.NetworkClient
import com.skyted.moviesearch.data.remote.api.OmdbApi
import com.skyted.moviesearch.data.repository.MovieRepository
import com.skyted.moviesearch.data.repository.MovieRepositoryImpl
import com.skyted.moviesearch.domain.usecase.GetMovieDetailUseCase
import com.skyted.moviesearch.domain.usecase.SearchMoviesUseCase

/**
 * Manual Dependency Injection container
 * Provides all application dependencies following Single Responsibility Principle
 * This is a simple Service Locator pattern without external DI libraries
 */
object AppModule {
    
    // Network layer
    private val networkClient: NetworkClient by lazy {
        NetworkClient()
    }
    
    private val omdbApi: OmdbApi by lazy {
        OmdbApi(
            networkClient = networkClient,
            apiKey = "fc07f088"
        )
    }
    
    // Repository layer
    private val movieRepository: MovieRepository by lazy {
        MovieRepositoryImpl(
            api = omdbApi
        )
    }
    
    // Use cases
    val searchMoviesUseCase: SearchMoviesUseCase by lazy {
        SearchMoviesUseCase(
            repository = movieRepository
        )
    }
    
    val getMovieDetailUseCase: GetMovieDetailUseCase by lazy {
        GetMovieDetailUseCase(
            repository = movieRepository
        )
    }
    
    /**
     * For testing purposes - allows injecting mock dependencies
     */
    fun provideSearchMoviesUseCase(repository: MovieRepository): SearchMoviesUseCase {
        return SearchMoviesUseCase(repository)
    }
    
    fun provideGetMovieDetailUseCase(repository: MovieRepository): GetMovieDetailUseCase {
        return GetMovieDetailUseCase(repository)
    }
}
