package com.example.recipiesapp.ui.viewModel

import com.example.recipiesapp.data.model.Meal



sealed class RecipeViewState {
    object loading : RecipeViewState()
    data class Success(val recipes : List<Meal>) : RecipeViewState()
    data class Error(val message : String) : RecipeViewState()
}

