package org.riezki.shared.di

import org.koin.dsl.module
import org.riezki.shared.domain.RecipeRepository

/**
 * @author riezky maisyar
 */

val repositoryModule = module {
    single { RecipeRepository() }
}