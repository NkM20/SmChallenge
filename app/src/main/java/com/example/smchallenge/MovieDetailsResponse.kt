package com.example.smchallenge

data class MovieDetailsResponse(
    val id: Int,
    val title: String?,          // Filme
    val name: String?,           // Série
    val overview: String?,
    val poster_path: String?,
    val backdrop_path: String?,
    val vote_average: Double,
    val release_date: String?,   // Filme
    val first_air_date: String?, // Série
    val genres: List<Genre>?,
    val tagline: String?,
    val runtime: Int?,           // Filme
    val episode_run_time: List<Int>?, // Série
    val credits: Credits?
)

data class Genre(
    val id: Int,
    val name: String
)

data class Credits(
    val cast: List<CastMember>,
    val crew: List<CrewMember>
)

data class CastMember(
    val id: Int,
    val name: String,
    val character: String,
    val profile_path: String?
)

data class CrewMember(
    val id: Int,
    val name: String,
    val job: String,
    val profile_path: String?
)
