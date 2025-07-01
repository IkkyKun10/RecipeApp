package org.riezki.root.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import org.riezki.details.DetailsScreen
import org.riezki.home.HomeScreen
import org.riezki.joke.JokeScreen
import org.riezki.saved.SavedScreen
import org.riezki.shared.navigation.Screen

/**
 * @author riezky maisyar
 */

@Composable
fun BottomBarNavigationGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        modifier = modifier
            .padding(
                top = paddingValues.calculateTopPadding(),
                bottom = paddingValues.calculateBottomPadding()
            ),
        navController = navController,
        startDestination = Screen.HomeGraph
    ) {
        navigation<Screen.HomeGraph>(
            startDestination = Screen.Home
        ) {
            composable<Screen.Home> {
                HomeScreen(
                    navigateToDetails = {
                        navController.navigate(
                            Screen.Details(it)
                        )
                    }
                )
            }

            composable<Screen.Details> {
                val reciperId = it.toRoute<Screen.Details>().id
                DetailsScreen(
                    id = reciperId,
                    navigateBack = { navController.navigateUp() }
                )
            }
        }
        composable<Screen.Saved> {
            SavedScreen(
                navigateToDetails = {
                    navController.navigate(Screen.Details(it))
                }
            )
        }

        composable<Screen.Joke> {
            JokeScreen()
        }
    }
}