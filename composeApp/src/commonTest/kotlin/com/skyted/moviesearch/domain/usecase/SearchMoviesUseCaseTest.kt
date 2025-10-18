package com.skyted.moviesearch.domain.usecase

import com.skyted.moviesearch.data.repository.FakeMovieRepository
import com.skyted.moviesearch.domain.model.Movie
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Unit tests for SearchMoviesUseCase
 */
class SearchMoviesUseCaseTest {
    
    private val fakeRepository = FakeMovieRepository()
    private val useCase = SearchMoviesUseCase(fakeRepository)
    
    @Test
    fun search with valid query returns success() = runTest {
        // Given
        val expectedMovies = listOf(
            Movie("tt1", "Test Movie 1", "2020", null),
            Movie("tt2", "Test Movie 2", "2021", null)
        )
        fakeRepository.moviesResult = expectedMovies
        
        // When
        val result = useCase("Test")
        
        // Then
        assertTrue(result.isSuccess)
        assertEquals(expectedMovies, result.getOrNull())
    }
    
    @Test
    fun search with query less than 3 characters returns failure() = runTest {
        // When
        val result = useCase("ab")
        
        // Then
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is IllegalArgumentException)
    }
    
    @Test
    fun search with empty query returns failure() = runTest {
        // When
        val result = useCase("")
        
        // Then
        assertTrue(result.isFailure)
    }
    
    @Test
    fun search with whitespace query returns failure() = runTest {
        // When
        val result = useCase("  ")
        
        // Then
        assertTrue(result.isFailure)
    }
    
    @Test
    fun search trims query before validation() = runTest {
        // Given
        val expectedMovies = listOf(Movie("tt1", "Test", "2020", null))
        fakeRepository.moviesResult = expectedMovies
        
        // When
        val result = useCase("  Test  ")
        
        // Then
        assertTrue(result.isSuccess)
    }
    
    @Test
    fun search with repository error returns failure() = runTest {
        // Given
        fakeRepository.shouldReturnError = true
        
        // When
        val result = useCase("Test")
        
        // Then
        assertTrue(result.isFailure)
    }
}
