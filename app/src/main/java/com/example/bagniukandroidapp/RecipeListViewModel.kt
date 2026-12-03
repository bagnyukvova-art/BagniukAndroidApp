package com.example.bagniukandroidapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RecipeListUiState(
    val recipes: List<Recipe> = emptyList(),
    val searchQuery: String = "",
    val favoritesOnly: Boolean = false
) {
    val visibleRecipes: List<Recipe>
        get() = recipes.filter { recipe ->
            val matchesSearch = recipe.title.contains(searchQuery, ignoreCase = true) ||
                recipe.category.name.contains(searchQuery, ignoreCase = true)
            matchesSearch && (!favoritesOnly || recipe.isFavorite)
        }
}

class RecipeListViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        RecipeListUiState(recipes = sampleRecipes)
    )
    val uiState: StateFlow<RecipeListUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onFavoritesFilterClick() {
        _uiState.update { it.copy(favoritesOnly = !it.favoritesOnly) }
    }

    fun onFavoriteClick(recipeId: Int) {
        _uiState.update { state ->
            state.copy(recipes = state.recipes.map { recipe ->
                if (recipe.id == recipeId) recipe.copy(isFavorite = !recipe.isFavorite)
                else recipe
            })
        }
    }
}
