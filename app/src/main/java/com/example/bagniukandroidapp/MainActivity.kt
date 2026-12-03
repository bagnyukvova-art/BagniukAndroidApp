package com.example.bagniukandroidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { RecipeCatalogScreen() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeCatalogScreen(recipeViewModel: RecipeListViewModel = viewModel()) {
    val uiState = recipeViewModel.uiState.collectAsStateWithLifecycle().value
    val visibleRecipes = uiState.visibleRecipes

    Scaffold(topBar = { TopAppBar(title = { Text("RecipeCatalogDemo") }) }) { innerPadding ->
        Column(Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp)) {
            Text("Каталог рецептів", style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp))
            Text("Рецепти, інгредієнти та ідеї для приготування",
                style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = recipeViewModel::onSearchQueryChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Пошук рецепта або категорії") },
                singleLine = true
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = recipeViewModel::onFavoritesFilterClick,
                modifier = Modifier.fillMaxWidth()) {
                Text(if (uiState.favoritesOnly) "Показати всі рецепти" else "Показати обране ❤️")
            }
            Text("Знайдено рецептів: ${visibleRecipes.size}",
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(vertical = 8.dp))
            if (visibleRecipes.isEmpty()) {
                Text("Нічого не знайдено. Змініть пошуковий запит.")
            } else {
                LazyColumn(Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(visibleRecipes, key = { it.id }) { recipe ->
                        RecipeCard(recipe) { recipeViewModel.onFavoriteClick(recipe.id) }
                    }
                }
            }
        }
    }
}

@Composable
private fun RecipeCard(recipe: Recipe, onFavoriteClick: () -> Unit) {
    Card(Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text(recipe.title, style = MaterialTheme.typography.titleMedium)
                Button(onClick = onFavoriteClick) {
                    Text(if (recipe.isFavorite) "❤️" else "♡")
                }
            }
            Text("Категорія: ${recipe.category}")
            Text("Час: ${recipe.cookingTimeMinutes} хв • ${recipe.calories} ккал")
            Text("Інгредієнтів: ${recipe.ingredients.size}")
            Text("Автор: ${recipe.author ?: "Невідомий"}")
        }
    }
}
