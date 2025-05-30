package com.example.smchallenge

import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Tv
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.*
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding


@Composable
fun MainScreen(viewModel: MainViewModel = viewModel()) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute == "movies" || currentRoute == "shows") {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == "movies",
                        onClick = { navController.navigate("movies") },
                        label = { Text("Movies") },
                        icon = { Icon(Icons.Filled.Movie, contentDescription = "Movies") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == "shows",
                        onClick = { navController.navigate("shows") },
                        label = { Text("TV Shows") },
                        icon = { Icon(Icons.Filled.Tv, contentDescription = "TV Shows") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "movies",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("movies") {
                MovieListScreen(viewModel = viewModel, navController = navController)
            }
            composable("shows") {
                TvShowListScreen(viewModel = viewModel, navController = navController)
            }
            composable("movie_details/{id}") { backStackEntry ->
                DetailsScreen(
                    id = backStackEntry.arguments?.getString("id"),
                    isMovie = true
                )
            }
            composable("tv_details/{id}") { backStackEntry ->
                DetailsScreen(
                    id = backStackEntry.arguments?.getString("id"),
                    isMovie = false
                )
            }
        }
    }
}
