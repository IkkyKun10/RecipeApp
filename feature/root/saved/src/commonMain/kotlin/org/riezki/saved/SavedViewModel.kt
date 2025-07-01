package org.riezki.saved

import androidx.lifecycle.ViewModel
import org.riezki.shared.domain.RecipeRepository

/**
 * @author riezky maisyar
 */

class SavedViewModel(
    private val repository: RecipeRepository
) : ViewModel() {

    // Changed to a function that will be called each time the data is needed
    fun getSavedRecipes() = repository.getSavedRecipes()
    val getAllRecipes = repository.getAllRecipes()

}
