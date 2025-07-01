package org.riezki.root.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector
import org.riezki.shared.navigation.Screen

/**
 * @author riezky maisyar
 */

sealed class BottomBarDestination(
    val screen: Screen,
    val icon: ImageVector
) {
    data object Home: BottomBarDestination(screen = Screen.Home, icon = Icons.Default.Home)
    data object Saved: BottomBarDestination(Screen.Saved, Icons.Default.Star)
    data object Joke: BottomBarDestination(Screen.Joke, Icons.Default.Face)
}

val bottomBarDestinations = listOf(
    BottomBarDestination.Home,
    BottomBarDestination.Saved,
    BottomBarDestination.Joke
)