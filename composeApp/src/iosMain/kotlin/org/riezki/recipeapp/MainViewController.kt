package org.riezki.recipeapp

import androidx.compose.ui.window.ComposeUIViewController
import org.riezki.recipeapp.di.initializeKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initializeKoin()
    }
) {
    App()
}