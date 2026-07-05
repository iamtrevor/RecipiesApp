package com.example.recipiesapp.ui.screens

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import com.example.recipiesapp.ui.components.ErrorComponent
import com.example.recipiesapp.ui.components.LoadingComponent
import com.example.recipiesapp.ui.components.SuccessComponent
import com.example.recipiesapp.ui.viewModel.RecipeViewIntent
import com.example.recipiesapp.ui.viewModel.RecipeViewModel
import com.example.recipiesapp.ui.viewModel.RecipeViewState


@Composable
fun HomeScreen(recipeViewModel : RecipeViewModel){

    val state by recipeViewModel.state
    Log.d("HomeScreen", "Current state: $state")


    when(state){
        is RecipeViewState.loading -> LoadingComponent()
        is RecipeViewState.Success -> {
            val recipes = (state as RecipeViewState.Success).recipes
            SuccessComponent(recipes = recipes, onSearchClicked = {
                recipeViewModel.processIntent(RecipeViewIntent.SearchRecipes(it))
            })
        }
        is RecipeViewState.Error -> {
            val message = (state as RecipeViewState.Error).message
            ErrorComponent(message = message, onRefreshedClicked = {
                recipeViewModel.processIntent(RecipeViewIntent.LoadRandomRecipe)
            })
        }
    }


    LaunchedEffect(Unit){
        Log.d("HomeScreen", "LaunchedEffect: Loading random recipe")
        recipeViewModel.processIntent(RecipeViewIntent.LoadRandomRecipe)
    }
}
