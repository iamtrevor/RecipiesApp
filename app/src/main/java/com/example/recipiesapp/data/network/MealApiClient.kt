package com.example.recipiesapp.data.network

import com.example.recipiesapp.data.model.Meal
import com.example.recipiesapp.data.model.MealResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import android.util.Log

object MealApiClient {

    private val apiClient = HttpClient(Android) {
        install(ContentNegotiation){
            json(Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
                prettyPrint = true
            })
        }
        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    Log.d("MealApiClient", message)
                }
            }
            level = LogLevel.ALL
        }
    }


    suspend fun getRandomRecipe() : List<Meal> {
        val url = "https://www.themealdb.com/api/json/v1/1/random.php"
        val response = apiClient.get(url).body<MealResponse>()
        return response.meals ?: emptyList()
    }


    suspend fun getSearchedRecipe(query : String) : List<Meal> {
        val url = "https://www.themealdb.com/api/json/v1/1/search.php?s=$query"
        val response = apiClient.get(url).body<MealResponse>()
        return response.meals ?: emptyList()
    }

}




