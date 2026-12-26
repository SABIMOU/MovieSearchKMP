package com.skyted.moviesearch.presentation.detail

import com.skyted.moviesearch.domain.usecase.GetMovieDetailUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for the movie detail screen
 * Follows MVVM pattern
 */
class DetailViewModel(
    private val getMovieDetailUseCase: GetMovieDetailUseCase
) {
    private val viewModelScope = CoroutineScope(Dispatchers.Main + Job())
    
    private var loadJob: Job? = null

    private val _state = MutableStateFlow(DetailState())
    val state: StateFlow<DetailState> = _state.asStateFlow()
    
    /**
     * Load movie details
     */
    fun loadMovieDetail(imdbId: String) {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _state.value = DetailState(isLoading = true)
            
            getMovieDetailUseCase(imdbId)
                .onSuccess { detail ->
                    _state.update { 
                        it.copy(
                            movieDetail = detail,
                            isLoading = false
                        )
                    }
                }
                .onFailure { exception ->
                    _state.update { 
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Failed to load movie details"
                        )
                    }
                }
        }
    }
    
    /**
     * Clean up resources
     */
    fun onCleared() {
        viewModelScope.coroutineContext[Job]?.cancel()
    }
}
