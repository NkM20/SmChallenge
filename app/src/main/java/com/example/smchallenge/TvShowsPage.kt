package com.example.smchallenge

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController

@Composable
fun TvShowListScreen(viewModel: MainViewModel, navController: NavController, modifier: Modifier = Modifier) {
    val shows = viewModel.shows.collectAsState().value
    LazyColumn(modifier = modifier.padding(16.dp)) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Top Rated TV Shows",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        items(shows) { show ->
            MovieCard(
                title = show.name ?: "Untitled Show",
                imageUrl = "https://image.tmdb.org/t/p/w500${show.poster_path}",
                voteAverage = show.vote_average,
                date = show.first_air_date,
                onClick = {
                    navController.navigate("tv_details/${show.id}")
                }
            )
        }
    }
}
