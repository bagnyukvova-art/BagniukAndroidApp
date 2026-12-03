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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { RecipeCatalogScreen() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeCatalogScreen() {
    var recipes by remember { mutableStateOf(sampleRecipes) }
    var searchText by remember { mutableStateOf("") }
    var favoritesOnly by remember { mutableStateOf(false) }

    val visibleRecipes = recipes.filter { recipe ->
        val matchesSearch = recipe.title.contains(searchText, ignoreCase = true) ||
            recipe.category.name.contains(searchText, ignoreCase = true)
        matchesSearch && (!favoritesOnly || recipe.isFavorite)
    }

    Scaffold(topBar = { TopAppBar(title = { Text("RecipeCatalogDemo") }) }) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp)
        ) {
            Text("Каталог рецептів", style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp))
            Text("Рецепти, інгредієнти та ідеї для приготування",
                style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Пошук рецепта або категорії") },
                singleLine = true
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = { favoritesOnly = !favoritesOnly }, modifier = Modifier.fillMaxWidth()) {
                Text(if (favoritesOnly) "Показати всі рецепти" else "Показати обране ❤️")
            }
            Text("Знайдено рецептів: ${visibleRecipes.size}",
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(vertical = 8.dp))
            if (visibleRecipes.isEmpty()) {
                Text("Нічого не знайдено. Змініть пошуковий запит.")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(visibleRecipes, key = { it.id }) { recipe ->
                        RecipeCard(recipe = recipe) {
                            recipes = recipes.map {
                                if (it.id == recipe.id) it.copy(isFavorite = !it.isFavorite) else it
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RecipeCard(recipe: Recipe, onFavoriteClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text(recipe.title, style = MaterialTheme.typography.titleMedium)
                Button(onClick = onFavoriteClick) { Text(if (recipe.isFavorite) "❤️" else "♡") }
            }
            Text("Категорія: ${recipe.category}")
            Text("Час: ${recipe.cookingTimeMinutes} хв • ${recipe.calories} ккал")
            Text("Інгредієнтів: ${recipe.ingredients.size}")
            Text("Автор: ${recipe.author ?: "Невідомий"}")
        }
    }
}
