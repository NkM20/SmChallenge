package com.example.smchallenge

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.launch

@Composable
fun DetailsScreen(id: String?, isMovie: Boolean) {
    val scope = rememberCoroutineScope()
    var details by remember { mutableStateOf<MovieDetailsResponse?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(id) {
        scope.launch {
            try {
                if (id != null) {
                    details = if (isMovie) {
                        RetrofitInstance.api.getMovieDetails(id)
                    } else {
                        RetrofitInstance.api.getTvDetails(id)
                    }
                }
            } catch (e: Exception) {
                error = "Erro ao carregar os detalhes: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else if (error != null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = error ?: "Erro desconhecido", color = Color.Red)
        }
    } else {
        details?.let { info ->
            val imageUrl = "https://image.tmdb.org/t/p/w500${info.poster_path}"
            val genres = info.genres?.joinToString(", ") { it.name } ?: "N/A"
            val duration = info.runtime ?: info.episode_run_time?.firstOrNull() ?: 0
            val releaseDate = info.release_date ?: info.first_air_date ?: "N/A"

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = rememberAsyncImagePainter(imageUrl),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = info.title ?: info.name ?: "No title",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(text = info.tagline ?: "", fontSize = 16.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Score: ${info.vote_average}")
                Text(text = "Release date: $releaseDate")
                Text(text = "Duration: $duration min")
                Text(text = "Genres: $genres")
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = info.overview ?: "No overview available.")
                Spacer(modifier = Modifier.height(24.dp))
                Text(text = "Main cast:", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                info.credits?.cast?.take(5)?.forEach {
                    Text(text = "${it.name} as ${it.character}")
                }
            }
        }
    }
}
