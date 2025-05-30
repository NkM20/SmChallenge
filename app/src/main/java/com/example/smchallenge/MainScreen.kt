package com.example.smchallenge

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MainScreen(modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()) {
    val movies = viewModel.movies.collectAsState().value
    val shows = viewModel.shows.collectAsState().value

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Top Rated Movies")
        LazyColumn {
            items(movies) { movie ->
                Text(text = movie.title ?: "Untitled Movie")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Top Rated TV Shows")
        LazyColumn {
            items(shows) { show ->
                Text(text = show.name ?: "Untitled Show")
            }
        }
    }
}
