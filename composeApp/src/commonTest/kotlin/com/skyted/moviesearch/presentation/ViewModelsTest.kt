package com.skyted.moviesearch.presentation

import com.skyted.moviesearch.data.repository.FakeMovieRepository
import com.skyted.moviesearch.domain.model.Movie
import com.skyted.moviesearch.domain.model.MovieDetail
import com.skyted.moviesearch.domain.usecase.GetMovieDetailUseCase
import com.skyted.moviesearch.domain.usecase.SearchMoviesUseCase
import com.skyted.moviesearch.presentation.detail.DetailViewModel
import com.skyted.moviesearch.presentation.search.SearchViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ViewModelsTest {

    private val dispatcher = StandardTestDispatcher()
    private val repository = FakeMovieRepository()

    @BeforeTest
    fun setUp() = Dispatchers.setMain(dispatcher)

    @AfterTest
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun une_recherche_reussie_affiche_les_films() = runTest(dispatcher) {
        repository.moviesResult = listOf(Movie("tt1", "Heat", "1995", null))
        val viewModel = SearchViewModel(SearchMoviesUseCase(repository))
        viewModel.onSearchQueryChange("heat")
        viewModel.onSearch()
        advanceUntilIdle()
        assertEquals(repository.moviesResult, viewModel.state.value.movies)
        assertFalse(viewModel.state.value.isLoading)
    }

    @Test
    fun aucun_resultat_n_est_pas_une_erreur() = runTest(dispatcher) {
        val viewModel = SearchViewModel(SearchMoviesUseCase(repository))
        viewModel.onSearchQueryChange("zzzz")
        viewModel.onSearch()
        advanceUntilIdle()
        assertNull(viewModel.state.value.error)
        assertTrue(viewModel.state.value.hasSearched)
    }

    @Test
    fun une_erreur_reseau_est_affichee() = runTest(dispatcher) {
        repository.shouldReturnError = true
        val viewModel = SearchViewModel(SearchMoviesUseCase(repository))
        viewModel.onSearchQueryChange("heat")
        viewModel.onSearch()
        advanceUntilIdle()
        assertEquals("Network error", viewModel.state.value.error)
    }

    @Test
    fun ouvrir_un_autre_film_efface_le_precedent() = runTest(dispatcher) {
        repository.movieDetailResult = MovieDetail("tt1", "Heat", "1995", null, "", "Mann", "8.3")
        val viewModel = DetailViewModel(GetMovieDetailUseCase(repository))
        viewModel.loadMovieDetail("tt1")
        advanceUntilIdle()
        assertEquals("Heat", viewModel.state.value.movieDetail?.title)

        repository.shouldReturnError = true
        viewModel.loadMovieDetail("tt2")
        advanceUntilIdle()
        assertNull(viewModel.state.value.movieDetail)
        assertEquals("Network error", viewModel.state.value.error)
    }
}
