package com.chema.consumoapis

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MovieRepository {

    private val api: APIService

    init {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://imdb.iamidiotareyoutoo.com")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        api = retrofit.create(APIService::class.java)
    }

    suspend fun searchMovies(query: String): Result<List<MovieResponse>> {
        return try {
            val response = api.findMovieByTitle(query)
            if (response.isSuccessful) {
                val movies = response.body()?.description ?: emptyList()
                Result.success(movies)
            } else {
                Result.failure(Exception("Error ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}