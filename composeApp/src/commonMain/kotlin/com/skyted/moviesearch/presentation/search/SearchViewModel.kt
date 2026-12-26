package com.skyted.moviesearch.presentation.search

import com.skyted.moviesearch.domain.usecase.SearchMoviesUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for the search screen
 * Follows MVVM pattern with unidirectional data flow
 */
class SearchViewModel(
    private val searchMoviesUseCase: SearchMoviesUseCase
) {
    private val viewModelScope = CoroutineScope(Dispatchers.Main + Job())
    
    private var searchJob: Job? = null

    private val _state = MutableStateFlow(SearchState())
    val state: StateFlow<SearchState> = _state.asStateFlow()
    
    /**
     * Update search query
     */
    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query, error = null) }
    }
    
    /**
     * Execute search
     */
    fun onSearch() {
        val query = _state.value.searchQuery
        
        if (query.trim().isEmpty()) {
            _state.update { it.copy(error = "Please enter a search term") }
            return
        }
        
        // Une nouvelle recherche annule la précédente, sinon une réponse lente pourrait l'écraser.
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null, hasSearched = true) }
            
            searchMoviesUseCase(query)
                .onSuccess { movies ->
                    _state.update { 
                        it.copy(
                            movies = movies,
                            isLoading = false
                        )
                    }
                }
                .onFailure { exception ->
                    _state.update { 
                        it.copy(
                            movies = emptyList(),
                            isLoading = false,
                            error = exception.message ?: "An error occurred"
                        )
                    }
                }
        }
    }
    
    /**
     * Clear search results
     */
    fun clearSearch() {
        _state.update { SearchState() }
    }
    
    /**
     * Clean up resources
     */
    fun onCleared() {
        viewModelScope.coroutineContext[Job]?.cancel()
    }
}
