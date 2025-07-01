package org.riezki.home

import androidx.lifecycle.ViewModel
import org.riezki.shared.domain.RecipeRepository

/**
 * @author riezky maisyar
 */

class HomeViewModel(
    private val repository: RecipeRepository
) : ViewModel() {
    fun getAllRecipes() = repository.getAllRecipes()
}