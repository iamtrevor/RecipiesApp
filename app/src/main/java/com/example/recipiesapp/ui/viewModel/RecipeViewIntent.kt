package com.example.recipiesapp.ui.viewModel

sealed class RecipeViewIntent {
    object LoadRandomRecipe : RecipeViewIntent()
    data class SearchRecipes(val query : String) : RecipeViewIntent()
}
