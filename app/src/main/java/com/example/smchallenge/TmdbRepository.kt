package com.example.smchallenge

import android.util.Log

class TmdbRepository {
    suspend fun getTopRatedMovies(): List<Movie> {
        return try {
            val response = RetrofitInstance.api.getTopRatedMovies()
            response.results ?: emptyList()
        } catch (e: Exception) {
            Log.e("TmdbRepository", "Error fetching movies: ${e.localizedMessage}", e)
            emptyList()
        }
    }

    suspend fun getTopRatedTvShows(): List<TvShow> {
        return try {
            val response = RetrofitInstance.api.getTopRatedTvShows()
            response.results ?: emptyList()
        } catch (e: Exception) {
            Log.e("TmdbRepository", "Error fetching TV shows: ${e.localizedMessage}", e)
            emptyList()
        }
    }
}
