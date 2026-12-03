package com.example.bagniukandroidapp

/**
 * Модель даних перенесена з Практичної роботи №1 (RecipeCatalogDemo).
 */
enum class RecipeCategory {
    BREAKFAST, LUNCH, DINNER, DESSERT, DRINK
}

data class Ingredient(
    val name: String,
    val amount: String
)

data class Recipe(
    val id: Int,
    val title: String,
    val category: RecipeCategory,
    val cookingTimeMinutes: Int,
    val calories: Int,
    val ingredients: List<Ingredient>,
    val steps: List<String>,
    val isFavorite: Boolean = false,
    val author: String? = null
)

/** Типізований результат операцій із каталогом рецептів. */
sealed class RecipeResult<out T> {
    data class Success<T>(val data: T) : RecipeResult<T>()
    data class Error(val message: String) : RecipeResult<Nothing>()
}

/** Тестові дані: ті самі шість рецептів, що й у Практичній роботі №1. */
val sampleRecipes = listOf(
    Recipe(
        id = 1,
        title = "Сирники класичні",
        category = RecipeCategory.BREAKFAST,
        cookingTimeMinutes = 20,
        calories = 350,
        ingredients = listOf(
            Ingredient("Сир кисломолочний", "400 г"),
            Ingredient("Яйце", "1 шт"),
            Ingredient("Борошно", "3 ст. л.")
        ),
        steps = listOf("Змішати сир з яйцем", "Додати борошно", "Сформувати сирники", "Обсмажити до золотистої скоринки"),
        isFavorite = true,
        author = "Шеф Євген"
    ),
    Recipe(
        id = 2,
        title = "Італійська Карбонара",
        category = RecipeCategory.DINNER,
        cookingTimeMinutes = 30,
        calories = 650,
        ingredients = listOf(
            Ingredient("Спагеті", "300 г"),
            Ingredient("Гуанчале", "150 г"),
            Ingredient("Жовтки", "4 шт"),
            Ingredient("Пекоріно Романо", "80 г")
        ),
        steps = listOf("Відварити пасту", "Обсмажити гуанчале", "Збити жовтки з сиром", "З'єднати все разом з гарячою пастою"),
        author = null
    ),
    Recipe(
        id = 3,
        title = "Шоколадний брауні",
        category = RecipeCategory.DESSERT,
        cookingTimeMinutes = 40,
        calories = 480,
        ingredients = listOf(
            Ingredient("Шоколад чорний", "200 г"),
            Ingredient("Вершкове масло", "150 г"),
            Ingredient("Цукор", "180 г"),
            Ingredient("Яйця", "3 шт")
        ),
        steps = listOf("Розтопити шоколад з маслом", "Збити яйця з цукром", "З'єднати суміші та додати борошно", "Випікати 25 хвилин"),
        isFavorite = true,
        author = "Кондитер Марія"
    ),
    Recipe(
        id = 4,
        title = "Овочевий салат Цезар",
        category = RecipeCategory.LUNCH,
        cookingTimeMinutes = 15,
        calories = 400,
        ingredients = listOf(
            Ingredient("Куряче філе", "200 г"),
            Ingredient("Листя салату", "пучок"),
            Ingredient("Соус Цезар", "50 г"),
            Ingredient("Сухарики", "40 г")
        ),
        steps = listOf("Обсмажити курку", "Порвати салат", "Додати соус і сухарики", "Перемішати"),
        author = "Шеф Євген"
    ),
    Recipe(
        id = 5,
        title = "Матча Латте",
        category = RecipeCategory.DRINK,
        cookingTimeMinutes = 5,
        calories = 120,
        ingredients = listOf(
            Ingredient("Порошок матча", "1 ч. л."),
            Ingredient("Вода", "50 мл"),
            Ingredient("Молоко", "200 мл")
        ),
        steps = listOf("Збити матча з гарячою водою", "Підігріти та збити молоко в піну", "Влити молоко до матча"),
        isFavorite = true,
        author = null
    ),
    Recipe(
        id = 6,
        title = "Оладки з кабачків",
        category = RecipeCategory.BREAKFAST,
        cookingTimeMinutes = 25,
        calories = 220,
        ingredients = listOf(
            Ingredient("Кабачок", "2 шт"),
            Ingredient("Яйце", "1 шт"),
            Ingredient("Борошно", "2 ст. л.")
        ),
        steps = listOf("Натерти кабачок", "Віджати зайвий сік", "Додати яйце і борошно", "Смажити на пательні"),
        author = "Домашня кухня"
    )
)
