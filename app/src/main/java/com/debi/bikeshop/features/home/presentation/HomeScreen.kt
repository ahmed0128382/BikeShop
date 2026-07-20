package com.debi.bikeshop.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.debi.bikeshop.core.ui.components.SearchTextField
import com.debi.bikeshop.core.ui.components.SectionTitle
import com.debi.bikeshop.core.ui.theme.DarkBackground
import com.debi.bikeshop.core.ui.theme.DeepSlate
import com.debi.bikeshop.features.home.presentation.components.BikeProductCard
import com.debi.bikeshop.features.home.presentation.components.HomeCategorySelector

@Composable
fun HomeScreen(
    onBikeSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepSlate, DarkBackground)))
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        SearchTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        HomeCategorySelector(
            categories = state.categories,
            selectedCategory = state.selectedCategory,
            onCategorySelected = { viewModel.selectCategory(it) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle(
            title = "Popular Models",
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        val filteredBikes = state.bikes.filter {
            (state.selectedCategory == "All" || it.category == state.selectedCategory) &&
                    it.name.contains(searchQuery, ignoreCase = true)
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            // FIXED: Using explicit parameters instead of mixing horizontal and bottom
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(filteredBikes, key = { it.id }) { bike ->
                BikeProductCard(
                    bike = bike,
                    onBikeClick = onBikeSelect,
                    onFavoriteToggle = { viewModel.toggleFavorite(it) }
                )
            }
        }
    }
}