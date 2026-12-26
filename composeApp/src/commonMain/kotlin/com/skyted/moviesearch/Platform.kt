package com.skyted.moviesearch

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Affiche une image distante, recadrée pour remplir l'espace. */
@Composable
expect fun RemoteImage(url: String, contentDescription: String, modifier: Modifier = Modifier)

/** Réagit au bouton retour du système, s'il existe. */
@Composable
expect fun SystemBackHandler(onBack: () -> Unit)
