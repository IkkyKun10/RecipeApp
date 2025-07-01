package org.riezki.recipeapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinContext
import org.riezki.navigation.RootNavigationGraph

@Composable
@Preview
fun App() {
    MaterialTheme {
        KoinContext {
            RootNavigationGraph()
        }
    }
}