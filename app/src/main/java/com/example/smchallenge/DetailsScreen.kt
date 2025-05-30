package com.example.smchallenge

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun DetailsScreen(id: String?, isMovie: Boolean) {
    var details by remember { mutableStateOf<MovieDetailsResponse?>(null) }

    LaunchedEffect(id) {
        id?.let {
            details = withContext(Dispatchers.IO) {
                if (isMovie) RetrofitInstance.api.getMovieDetails(it, "credits")
                else RetrofitInstance.api.getTvDetails(it, "credits")
            }
        }
    }

    details?.let { item ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            item.poster_path?.let { poster ->
                val imageUrl = "https://image.tmdb.org/t/p/w500$poster"
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(imageUrl),
                        contentDescription = item.title ?: item.name,
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .aspectRatio(2f / 3f)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            // Título
            Text(
                text = if (isMovie) item.title ?: "Untitled Movie" else item.name ?: "Untitled Show",
                style = MaterialTheme.typography.headlineSmall
            )

            // Tagline
            item.tagline?.takeIf { it.isNotEmpty() }?.let { tagline ->
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "\"$tagline\"",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // Duração ou número de episódios
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isMovie)
                    "${item.runtime ?: 0} min"
                else
                    "${item.number_of_episodes ?: 0} episodes",
                style = MaterialTheme.typography.bodyMedium
            )

            // Géneros
            item.genres?.take(4)?.let { genres ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Genres: " + genres.joinToString(", ") { it.name },
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Sinopse
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = item.overview ?: "No overview available.")

            // Elenco
            item.credits?.cast?.take(10)?.let { castList ->
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Cast:",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow {
                    items(castList) { cast ->
                        Column(
                            modifier = Modifier
                                .width(100.dp)
                                .padding(end = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            val castImageUrl = cast.profile_path?.let { "https://image.tmdb.org/t/p/w185$it" }
                            castImageUrl?.let {
                                Image(
                                    painter = rememberAsyncImagePainter(it),
                                    contentDescription = cast.name,
                                    modifier = Modifier
                                        .size(80.dp)
                                        .clip(RoundedCornerShape(8.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                            }
                            Text(text = cast.name ?: "", style = MaterialTheme.typography.bodySmall)
                            Text(
                                text = cast.character ?: "",
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}
