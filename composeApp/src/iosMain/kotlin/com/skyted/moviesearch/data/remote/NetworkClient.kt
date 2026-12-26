package com.skyted.moviesearch.data.remote

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.Foundation.NSData
import platform.Foundation.NSHTTPURLResponse
import platform.Foundation.NSURL
import platform.Foundation.NSURLSession
import platform.Foundation.dataTaskWithURL
import platform.posix.memcpy
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal actual suspend fun performHttpGet(url: String): String = downloadBytes(url).decodeToString()

/** Télécharge une ressource avec NSURLSession. */
internal suspend fun downloadBytes(url: String): ByteArray = suspendCancellableCoroutine { continuation ->
    val nsUrl = NSURL.URLWithString(url)
    if (nsUrl == null) {
        continuation.resumeWithException(IllegalArgumentException("Invalid URL"))
        return@suspendCancellableCoroutine
    }
    val task = NSURLSession.sharedSession.dataTaskWithURL(nsUrl) { data, response, error ->
        val status = (response as? NSHTTPURLResponse)?.statusCode?.toInt()
        when {
            error != null -> continuation.resumeWithException(Exception(error.localizedDescription))
            status != 200 -> continuation.resumeWithException(Exception("HTTP error code: $status"))
            else -> continuation.resume(data?.toByteArray() ?: ByteArray(0))
        }
    }
    continuation.invokeOnCancellation { task.cancel() }
    task.resume()
}

@OptIn(ExperimentalForeignApi::class)
private fun NSData.toByteArray(): ByteArray {
    val size = length.toInt()
    if (size == 0) return ByteArray(0)
    return ByteArray(size).apply {
        usePinned { memcpy(it.addressOf(0), bytes, length) }
    }
}
