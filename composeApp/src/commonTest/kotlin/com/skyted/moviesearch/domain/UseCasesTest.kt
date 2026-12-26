package com.skyted.moviesearch.domain

import com.skyted.moviesearch.data.repository.FakeMovieRepository
import com.skyted.moviesearch.domain.model.Movie
import com.skyted.moviesearch.domain.usecase.GetMovieDetailUseCase
import com.skyted.moviesearch.domain.usecase.SearchMoviesUseCase
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UseCasesTest {

    private val repository = FakeMovieRepository()

    @Test
    fun la_recherche_demande_trois_caracteres() = runTest {
        val search = SearchMoviesUseCase(repository)
        assertTrue(search("ab").isFailure)
        assertTrue(search("  a  ").isFailure)
        assertTrue(search("abc").isSuccess)
    }

    @Test
    fun la_recherche_renvoie_les_films_du_depot() = runTest {
        repository.moviesResult = listOf(Movie("tt1", "Heat", "1995", null))
        assertEquals(repository.moviesResult, SearchMoviesUseCase(repository)("heat").getOrNull())
    }

    @Test
    fun le_detail_refuse_un_identifiant_vide() = runTest {
        assertTrue(GetMovieDetailUseCase(repository)(" ").isFailure)
    }
}
