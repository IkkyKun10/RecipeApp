package org.riezki.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import org.riezki.shared.component.RecipeView

/**
 * @author riezky maisyar
 */

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    navigateToDetails: (Int) -> Unit
) {
    val viewModel = koinViewModel<HomeViewModel>()
    val recipes = viewModel.getAllRecipes()

    Scaffold {
        LazyVerticalStaggeredGrid(
            modifier = modifier
                .padding(horizontal = 12.dp),
            columns = StaggeredGridCells.Fixed(2),
            verticalItemSpacing = 12.dp,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = recipes,
                key = { it.id }
            ) {
                RecipeView(
                    recipe = it,
                    onClick = navigateToDetails
                )
            }
        }
    }
}