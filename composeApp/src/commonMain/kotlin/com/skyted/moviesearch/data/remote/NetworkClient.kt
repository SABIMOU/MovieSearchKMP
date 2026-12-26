package com.skyted.moviesearch.data.remote

/** Client HTTP minimal. Une interface, pour pouvoir le remplacer dans les tests. */
fun interface NetworkClient {
    /** Effectue une requête GET et renvoie le corps de la réponse. */
    suspend fun get(url: String): String
}

/** Implémentation propre à chaque plateforme (HttpURLConnection ou NSURLSession). */
class PlatformNetworkClient : NetworkClient {
    override suspend fun get(url: String): String = performHttpGet(url)
}

internal expect suspend fun performHttpGet(url: String): String
