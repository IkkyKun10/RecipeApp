package org.riezki.shared.domain

/**
 * @author riezky maisyar
 */

class RecipeRepository {
    fun getAllRecipes() = foodRecipes
    fun getSelectedRecipe(id: Int) = foodRecipes.first { it.id == id }
    fun getSavedRecipes() = foodRecipes.filter { it.isFavorite }
    fun toggleFavorite(recipeId: Int) {
        val index = foodRecipes.indexOfFirst { it.id == recipeId }
        if (index != -1 ) {
            val recipe = foodRecipes[index]
            foodRecipes[index] = recipe.copy(isFavorite = !recipe.isFavorite)
        }
    }
}