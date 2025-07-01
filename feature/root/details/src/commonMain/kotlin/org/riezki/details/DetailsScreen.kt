package org.riezki.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skydoves.landscapist.ImageOptions
import com.skydoves.landscapist.coil3.CoilImage
import org.koin.compose.viewmodel.koinViewModel
import org.riezki.details.component.ExpandableCard
import org.riezki.details.domain.RecipeCard

/**
 * @author riezky maisyar
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    modifier: Modifier = Modifier,
    id: Int,
    navigateBack: () -> Unit,
) {
    val viewModel = koinViewModel<DetailsViewModel>()
    val selectedRecipe = viewModel.getSelectedRecipe(id)
    var expandedRecipeCard by remember { mutableStateOf<RecipeCard?>(null) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Details",
                    )
                },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            viewModel.toggleFavorite(id)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            modifier = Modifier
                                .alpha(
                                    if (selectedRecipe.isFavorite) 1f else 0.38f
                                ),
                            contentDescription = "Favorite Icon"
                        )
                    }
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = it.calculateTopPadding())
                .padding(horizontal = 12.dp)
                .verticalScroll(rememberScrollState())
        ) {
            CoilImage(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .height(300.dp)
                    .fillMaxWidth(),
                imageModel = { selectedRecipe.image },
                imageOptions = ImageOptions(
                    alignment = Alignment.Center,
                    contentScale = ContentScale.Crop
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = selectedRecipe.category,
                    modifier = Modifier.alpha(0.5f),
                    fontSize = androidx.compose.material3.MaterialTheme.typography.bodyMedium.fontSize
                )
                SuggestionChip(
                    onClick = {},
                    label = {
                        Text(
                            text = "${selectedRecipe.preparationTime} mins",
                            fontSize = MaterialTheme.typography.bodySmall.fontSize
                        )
                    }
                )
            }
            Text(
                text = selectedRecipe.title,
                fontSize = MaterialTheme.typography.titleLarge.fontSize,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = selectedRecipe.description
            )
            Spacer(modifier = Modifier.height(24.dp))
            ExpandableCard(
                expanded = expandedRecipeCard == RecipeCard.Ingredients,
                title = "Ingredients",
                description = selectedRecipe.ingredients,
                onClick = {
                    expandedRecipeCard = if (expandedRecipeCard == RecipeCard.Ingredients) {
                        null
                    } else {
                        RecipeCard.Ingredients
                    }
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
            ExpandableCard(
                expanded = expandedRecipeCard == RecipeCard.Instructions,
                title = "Ingredients",
                description = selectedRecipe.instructions,
                onClick = {
                    expandedRecipeCard = if (expandedRecipeCard == RecipeCard.Instructions) {
                        null
                    } else {
                        RecipeCard.Instructions
                    }
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}