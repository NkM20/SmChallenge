package com.example.smchallenge

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@Composable
fun TvShowListScreen(viewModel: MainViewModel, modifier: Modifier = Modifier) {
    val shows = viewModel.shows.collectAsState().value
    LazyColumn(modifier = modifier.padding(16.dp)) {
        items(shows) { show ->
            MovieCard(
                title = show.name ?: "Untitled Show",
                imageUrl = "https://image.tmdb.org/t/p/w500${show.poster_path}"
            )
        }
    }
}
