package com.skyted.moviesearch

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.layout.ContentScale
import com.skyted.moviesearch.data.remote.downloadBytes
import kotlin.coroutines.cancellation.CancellationException
import org.jetbrains.skia.Image as SkiaImage

@Composable
actual fun RemoteImage(url: String, contentDescription: String, modifier: Modifier) {
    val bitmap by produceState<ImageBitmap?>(null, url) {
        value = try {
            SkiaImage.makeFromEncoded(downloadBytes(url)).toComposeImageBitmap()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        }
    }
    Box(modifier) {
        bitmap?.let {
            Image(it, contentDescription, modifier = Modifier.matchParentSize(), contentScale = ContentScale.Crop)
        }
    }
}

/** iOS n'a pas de bouton retour système : la flèche de l'écran suffit. */
@Composable
actual fun SystemBackHandler(onBack: () -> Unit) = Unit
