package com.example.recipiesapp.ui.viewModel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipiesapp.data.network.MealApiClient
import kotlinx.coroutines.launch

class RecipeViewModel : ViewModel() {

    private val _state = mutableStateOf<RecipeViewState>(RecipeViewState.loading)
    val state : State<RecipeViewState> = _state


    fun processIntent(intent : RecipeViewIntent) {
        when(intent){
            is RecipeViewIntent.LoadRandomRecipe -> loadRandomRecipe()
            is RecipeViewIntent.SearchRecipes -> searchRecipe(intent.query)
        }
    }


    private fun loadRandomRecipe(){
        viewModelScope.launch {
            Log.d("RecipeViewModel", "Loading random recipe...")
            _state.value = RecipeViewState.loading
            try {
                val recipes = MealApiClient.getRandomRecipe()
                Log.d("RecipeViewModel", "Loaded ${recipes.size} recipes")
                _state.value = RecipeViewState.Success(recipes)
            } catch (e : Exception) {
                Log.e("RecipeViewModel", "Error fetching Recipe", e)
                _state.value = RecipeViewState.Error("Error fetching Recipe: ${e.message}")
            }
        }
    }




    private fun searchRecipe(query : String){
        viewModelScope.launch {
            Log.d("RecipeViewModel", "Searching for recipe: $query")
            _state.value = RecipeViewState.loading
            try{
                val recipes = MealApiClient.getSearchedRecipe(query)
                Log.d("RecipeViewModel", "Found ${recipes.size} recipes")
                _state.value = RecipeViewState.Success(recipes)
            } catch (e : Exception){
                Log.e("RecipeViewModel", "Error searching Recipe", e)
                _state.value = RecipeViewState.Error("Error fetching Recipe: ${e.message}")
            }
        }
    }


}



