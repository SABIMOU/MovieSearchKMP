package com.skyted.moviesearch.presentation.search

import com.skyted.moviesearch.data.repository.FakeMovieRepository
import com.skyted.moviesearch.domain.model.Movie
import com.skyted.moviesearch.domain.usecase.SearchMoviesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import kotlin.test.*

/**
 * Unit tests for SearchViewModel
 */
@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {
    
    private lateinit var fakeRepository: FakeMovieRepository
    private lateinit var searchMoviesUseCase: SearchMoviesUseCase
    private lateinit var viewModel: SearchViewModel
    
    @BeforeTest
    fun setup() {
        Dispatchers.setMain(StandardTestDispatcher())
        fakeRepository = FakeMovieRepository()
        searchMoviesUseCase = SearchMoviesUseCase(fakeRepository)
        viewModel = SearchViewModel(searchMoviesUseCase)
    }
    
    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
        viewModel.onCleared()
    }
    
    @Test
    fun initial state is correct() {
        assertEquals("", viewModel.state.value.searchQuery)
        assertEquals(emptyList(), viewModel.state.value.movies)
        assertFalse(viewModel.state.value.isLoading)
        assertNull(viewModel.state.value.error)
        assertFalse(viewModel.state.value.hasSearched)
    }
    
    @Test
    fun onSearchQueryChange updates search query() {
        // When
        viewModel.onSearchQueryChange("Batman")
        
        // Then
        assertEquals("Batman", viewModel.state.value.searchQuery)
    }
    
    @Test
    fun onSearch with empty query shows error() {
        // When
        viewModel.onSearch()
        
        // Then
        assertNotNull(viewModel.state.value.error)
    }
    
    @Test
    fun clearSearch resets state() = runTest {
        // Given
        viewModel.onSearchQueryChange("Batman")
        
        // When
        viewModel.clearSearch()
        
        // Then
        assertEquals("", viewModel.state.value.searchQuery)
        assertEquals(emptyList(), viewModel.state.value.movies)
    }
}
