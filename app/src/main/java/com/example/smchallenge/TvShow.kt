package com.example.smchallenge

data class TvShowResponse(val results: List<TvShow>)
data class TvShow(
    val id: Int,
    val name: String,
    val poster_path: String?
)
