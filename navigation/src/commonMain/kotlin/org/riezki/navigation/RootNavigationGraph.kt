package org.riezki.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.riezki.root.RootScreen
import org.riezki.settings.SettingsScreen
import org.riezki.shared.navigation.Screen

/**
 * @author riezky maisyar
 */

@Composable
fun RootNavigationGraph(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Root
    ) {
        composable<Screen.Root> {
            RootScreen(
                navigateToSettings = {
                    navController.navigate(Screen.Settings)
                }
            )
        }
        composable<Screen.Settings> {
            SettingsScreen(navigateBack = { navController.navigateUp() })
        }
    }
}