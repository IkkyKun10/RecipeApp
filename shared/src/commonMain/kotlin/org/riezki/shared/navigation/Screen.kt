package org.riezki.shared.navigation

import kotlinx.serialization.Serializable

/**
 * @author riezky maisyar
 */

sealed class Screen {
    @Serializable
    data object Root: Screen()

    @Serializable
    data object HomeGraph: Screen()

    @Serializable
    data object Home: Screen()

    @Serializable
    data object Saved: Screen()

    @Serializable
    data object Joke: Screen()

    @Serializable
    data object Settings: Screen()

    @Serializable
    data class Details(val id: Int) : Screen()
}