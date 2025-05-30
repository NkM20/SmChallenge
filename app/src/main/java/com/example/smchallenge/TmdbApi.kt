package com.example.smchallenge

import retrofit2.http.GET

interface TmdbApi {
    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(): MovieResponse

    @GET("tv/top_rated")
    suspend fun getTopRatedTvShows(): TvShowResponse
}
