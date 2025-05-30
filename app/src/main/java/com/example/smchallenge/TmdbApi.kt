package com.example.smchallenge

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(): MovieResponse

    @GET("tv/top_rated")
    suspend fun getTopRatedTvShows(): TvShowResponse

    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: String,
        @Query("append_to_response") appendToResponse: String = "credits"
    ): MovieDetailsResponse

    @GET("tv/{tv_id}")
    suspend fun getTvDetails(
        @Path("tv_id") tvId: String,
        @Query("append_to_response") appendToResponse: String = "credits"
    ): MovieDetailsResponse
}
