package org.riezki.details

import androidx.lifecycle.ViewModel
import org.riezki.shared.domain.RecipeRepository

/**
 * @author riezky maisyar
 */

class DetailsViewModel(
    private val repository: RecipeRepository
) : ViewModel() {
    fun getSelectedRecipe(id: Int) = repository.getSelectedRecipe(id)
    fun toggleFavorite(id: Int) = repository.toggleFavorite(id)
}