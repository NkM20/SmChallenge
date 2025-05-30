package com.example.smchallenge

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Tv
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MainScreen(viewModel: MainViewModel = viewModel()) {
    var selectedScreen by remember { mutableStateOf("movies") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedScreen == "movies",
                    onClick = { selectedScreen = "movies" },
                    label = { Text("Movies") },
                    icon = { Icon(Icons.Filled.Movie, contentDescription = "Movies") }
                )
                NavigationBarItem(
                    selected = selectedScreen == "shows",
                    onClick = { selectedScreen = "shows" },
                    label = { Text("TV Shows") },
                    icon = { Icon(Icons.Filled.Tv, contentDescription = "TV Shows") }
                )
            }
        }
    ) { innerPadding ->
        when (selectedScreen) {
            "movies" -> MovieListScreen(viewModel, Modifier.padding(innerPadding))
            "shows" -> TvShowListScreen(viewModel, Modifier.padding(innerPadding))
        }
    }
}
