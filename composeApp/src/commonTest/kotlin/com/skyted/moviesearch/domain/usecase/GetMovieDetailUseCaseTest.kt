package com.skyted.moviesearch.domain.usecase

import com.skyted.moviesearch.data.repository.FakeMovieRepository
import com.skyted.moviesearch.domain.model.MovieDetail
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Unit tests for GetMovieDetailUseCase
 */
class GetMovieDetailUseCaseTest {
    
    private val fakeRepository = FakeMovieRepository()
    private val useCase = GetMovieDetailUseCase(fakeRepository)
    
    @Test
    fun get movie detail with valid id returns success() = runTest {
        // Given
        val expectedDetail = MovieDetail(
            imdbId = "tt1234567",
            title = "Test Movie",
            year = "2020",
            posterUrl = null,
            plot = "Test plot",
            director = "Test Director",
            imdbRating = "8.5"
        )
        fakeRepository.movieDetailResult = expectedDetail
        
        // When
        val result = useCase("tt1234567")
        
        // Then
        assertTrue(result.isSuccess)
        assertEquals(expectedDetail, result.getOrNull())
    }
    
    @Test
    fun get movie detail with empty id returns failure() = runTest {
        // When
        val result = useCase("")
        
        // Then
        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is IllegalArgumentException)
    }
    
    @Test
    fun get movie detail with blank id returns failure() = runTest {
        // When
        val result = useCase("   ")
        
        // Then
        assertTrue(result.isFailure)
    }
    
    @Test
    fun get movie detail with repository error returns failure() = runTest {
        // Given
        fakeRepository.shouldReturnError = true
        
        // When
        val result = useCase("tt1234567")
        
        // Then
        assertTrue(result.isFailure)
    }
}
