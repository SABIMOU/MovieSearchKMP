package com.skyted.moviesearch.data.remote

import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

/**
 * Manual HTTP client for making network requests
 * Platform-specific implementations will be provided via expect/actual
 */
class NetworkClient {
    
    /**
     * Performs a GET request to the specified URL
     * @param url The complete URL to fetch
     * @return The response body as a String
     */
    suspend fun get(url: String): String {
        return performHttpGet(url)
    }
}

/**
 * Platform-specific HTTP GET implementation
 */
internal expect suspend fun performHttpGet(url: String): String
