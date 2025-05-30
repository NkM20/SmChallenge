package com.example.smchallenge

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailsScreen(id: String?, isMovie: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = if (isMovie) "Movie Details" else "TV Show Details")
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "ID: $id")
        // Aqui depois podes buscar mais info da API com base no ID
    }
}
