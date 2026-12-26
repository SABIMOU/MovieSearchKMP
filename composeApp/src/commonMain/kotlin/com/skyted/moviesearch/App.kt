package com.skyted.moviesearch

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.skyted.moviesearch.di.AppModule
import com.skyted.moviesearch.presentation.detail.DetailScreen
import com.skyted.moviesearch.presentation.detail.DetailViewModel
import com.skyted.moviesearch.presentation.search.SearchScreen
import com.skyted.moviesearch.presentation.search.SearchViewModel

/**
 * Main application composable
 * Handles navigation and screen management
 */
@Composable
fun App(omdbApiKey: String) {
    MaterialTheme {
        val appModule = remember(omdbApiKey) { AppModule(omdbApiKey) }
        var currentScreen by remember { mutableStateOf<Screen>(Screen.Search) }
        var selectedMovieId by remember { mutableStateOf<String?>(null) }
        
        // ViewModels
        val searchViewModel = remember { 
            SearchViewModel(appModule.searchMoviesUseCase) 
        }
        val detailViewModel = remember { 
            DetailViewModel(appModule.getMovieDetailUseCase) 
        }
        
        when (currentScreen) {
            is Screen.Search -> {
                SearchScreen(
                    viewModel = searchViewModel,
                    onMovieClick = { imdbId ->
                        selectedMovieId = imdbId
                        currentScreen = Screen.Detail
                    }
                )
            }
            is Screen.Detail -> {
                SystemBackHandler { currentScreen = Screen.Search }
                selectedMovieId?.let { imdbId ->
                    DetailScreen(
                        viewModel = detailViewModel,
                        imdbId = imdbId,
                        onBackClick = {
                            currentScreen = Screen.Search
                        }
                    )
                }
            }
        }
        
        DisposableEffect(Unit) {
            onDispose {
                searchViewModel.onCleared()
                detailViewModel.onCleared()
            }
        }
    }
}

/**
 * Sealed class representing app screens
 */
sealed class Screen {
    object Search : Screen()
    object Detail : Screen()
}
