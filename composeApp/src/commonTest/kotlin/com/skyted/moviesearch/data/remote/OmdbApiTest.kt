package com.skyted.moviesearch.data.remote

import com.skyted.moviesearch.data.remote.api.OmdbApi
import com.skyted.moviesearch.data.repository.MovieRepositoryImpl
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class OmdbApiTest {

    private var requestedUrl = ""

    private fun api(body: String, key: String = "cle") = OmdbApi({ url -> requestedUrl = url; body }, key)

    @Test
    fun la_recherche_est_encodee_dans_l_url() = runTest {
        api("""{"Response":"True","Search":[]}""").searchMovies("star wars & été")
        assertEquals("https://www.omdbapi.com/?s=star%20wars%20%26%20%C3%A9t%C3%A9&apikey=cle", requestedUrl)
    }

    @Test
    fun les_films_sont_convertis_et_les_incomplets_ignores() = runTest {
        val repository = MovieRepositoryImpl(
            api(
                """{"Search":[{"Title":"Heat","Year":"1995","imdbID":"tt0113277","Poster":"N/A"},
                   {"Title":"Sans identifiant"}],"totalResults":"2","Response":"True"}"""
            )
        )
        val movie = repository.searchMovies("heat").getOrThrow().single()
        assertEquals("tt0113277", movie.imdbId)
        assertNull(movie.posterUrl)
    }

    @Test
    fun le_message_d_erreur_d_omdb_est_transmis() = runTest {
        val result = api("""{"Response":"False","Error":"Movie not found!"}""").searchMovies("zzz")
        assertEquals("Movie not found!", result.exceptionOrNull()?.message)
    }

    @Test
    fun sans_cle_aucune_requete_n_est_envoyee() = runTest {
        assertTrue(api("{}", key = "").searchMovies("heat").isFailure)
        assertEquals("", requestedUrl)
    }
}
