package com.skyted.moviesearch.data.remote

import kotlinx.cinterop.*
import platform.Foundation.*
import platform.darwin.NSObject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

/**
 * iOS implementation of HTTP GET using URLSession
 */
@OptIn(ExperimentalForeignApi::class)
internal actual suspend fun performHttpGet(url: String): String = suspendCoroutine { continuation ->
    val nsUrl = NSURL(string = url)
    val request = NSMutableURLRequest(uRL = nsUrl)
    request.setHTTPMethod("GET")
    
    val session = NSURLSession.sharedSession()
    val task = session.dataTaskWithRequest(request) { data, response, error ->
        when {
            error != null -> {
                continuation.resumeWithException(
                    Exception("Network error: ${error.localizedDescription}")
                )
            }
            data != null -> {
                val responseString = NSString.create(
                    data = data,
                    encoding = NSUTF8StringEncoding
                ) as String
                continuation.resume(responseString)
            }
            else -> {
                continuation.resumeWithException(Exception("Empty response"))
            }
        }
    }
    task.resume()
}
