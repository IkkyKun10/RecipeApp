package org.riezki.di

import org.koin.dsl.module
import org.riezki.details.DetailsViewModel
import org.riezki.home.HomeViewModel
import org.riezki.saved.SavedViewModel

/**
 * @author riezky maisyar
 */

val appModules = module {
    single { HomeViewModel(get()) }
    single { DetailsViewModel(get()) }
    single { SavedViewModel(get()) }
}