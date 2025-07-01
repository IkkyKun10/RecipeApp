package org.riezki.saved

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import org.riezki.shared.component.RecipeView

/**
 * @author riezky maisyar
 */

@Composable
fun SavedScreen(
    modifier: Modifier = Modifier,
    navigateToDetails: (Int) -> Unit
) {
    val viewModel = koinViewModel<SavedViewModel>()
    val favoriteRecipes = viewModel.getSavedRecipes()

    Scaffold {
        if (favoriteRecipes.isNotEmpty()) {
            LazyVerticalStaggeredGrid(
                modifier = modifier
                    .padding(horizontal = 12.dp),
                columns = StaggeredGridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalItemSpacing = 12.dp
            ) {
                items(
                    items = favoriteRecipes,
                    key = { it.id }
                ) {
                    RecipeView(
                        recipe = it,
                        onClick = navigateToDetails,
                    )
                }
            }
        } else {
            Box(
                modifier = modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No saved recipes yet.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}