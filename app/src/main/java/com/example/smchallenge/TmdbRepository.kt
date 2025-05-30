package com.example.smchallenge

class TmdbRepository {
    suspend fun getTopRatedMovies(): List<Movie> = RetrofitInstance.api.getTopRatedMovies().results
    suspend fun getTopRatedTvShows(): List<TvShow> = RetrofitInstance.api.getTopRatedTvShows().results
}
