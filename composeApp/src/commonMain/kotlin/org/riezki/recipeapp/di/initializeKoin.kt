package org.riezki.recipeapp.di

import org.koin.core.context.startKoin
import org.riezki.di.appModules
import org.riezki.shared.di.repositoryModule

/**
 * @author riezky maisyar
 */

fun initializeKoin() {
    startKoin {
        modules(repositoryModule, appModules)
    }
}