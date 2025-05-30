package com.example.smchallenge

data class MovieDetailsResponse(
    val id: Int,
    val title: String?,
    val overview: String?,
    val credits: Credits?,
    val images: Images?,
    val videos: Videos?
)

data class Credits(
    val cast: List<CastMember>?,
    val crew: List<CrewMember>?
)

data class CastMember(
    val id: Int,
    val name: String?,
    val character: String?,
    val profile_path: String?
)

data class CrewMember(
    val id: Int,
    val name: String?,
    val job: String?,
    val profile_path: String?
)

data class Images(
    val backdrops: List<ImageItem>?,
    val posters: List<ImageItem>?
)

data class ImageItem(
    val file_path: String?
)

data class Videos(
    val results: List<VideoItem>?
)

data class VideoItem(
    val key: String?,
    val name: String?,
    val site: String?,
    val type: String?
)
