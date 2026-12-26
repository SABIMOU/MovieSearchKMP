package com.skyted.moviesearch

import androidx.compose.ui.window.ComposeUIViewController

/** Point d'entrée iOS, appelé depuis ContentView.swift. */
fun MainViewController(omdbApiKey: String) = ComposeUIViewController { App(omdbApiKey) }
