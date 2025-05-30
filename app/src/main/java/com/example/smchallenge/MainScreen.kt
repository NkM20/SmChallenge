package com.example.smchallenge

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberImagePainter

@Composable
fun MainScreen(modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()) {
    val movies by viewModel.movies.collectAsState()
    val shows by viewModel.shows.collectAsState()

    Column(modifier = modifier.padding(16.dp)) {
        Text("Top Rated Movies", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        LazyRow {
            items(movies) { movie ->
                Image(
                    painter = rememberImagePainter("https://image.tmdb.org/t/p/w500${movie.poster_path}"),
                    contentDescription = movie.title,
                    modifier = Modifier
                        .padding(4.dp)
                        .size(120.dp, 180.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Top Rated TV Shows", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        LazyRow {
            items(shows) { show ->
                Image(
                    painter = rememberImagePainter("https://image.tmdb.org/t/p/w500${show.poster_path}"),
                    contentDescription = show.name,
                    modifier = Modifier
                        .padding(4.dp)
                        .size(120.dp, 180.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
