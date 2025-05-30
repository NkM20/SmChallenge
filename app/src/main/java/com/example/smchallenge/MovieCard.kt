package com.example.smchallenge

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import java.text.SimpleDateFormat
import java.util.*

fun formatDate(isoDate: String?): String? {
    return try {
        isoDate?.let {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val outputFormat = SimpleDateFormat("MMM dd, yyyy", Locale.US)
            val date = inputFormat.parse(it)
            date?.let { outputFormat.format(it) }
        }
    } catch (e: Exception) {
        null
    }
}

@Composable
fun MovieCard(
    title: String,
    imageUrl: String?,
    voteAverage: Double?,
    date: String?,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            Box {
                Image(
                    painter = rememberAsyncImagePainter(imageUrl),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(100.dp)
                        .aspectRatio(2 / 3f)
                )
                voteAverage?.let { rating ->
                    val backgroundColor = when {
                        rating >= 7.0 -> Color(0xFF21D07A)
                        rating >= 5.0 -> Color(0xFFD2D531)
                        else -> Color(0xFFDB2360)
                    }
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(32.dp)
                            .align(Alignment.BottomStart)
                            .offset(x = 8.dp, y = (-8).dp)
                            .background(color = backgroundColor, shape = CircleShape)
                    ) {
                        Text(
                            text = "%.1f".format(rating),
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.align(Alignment.CenterVertically)
            ) {
                Text(text = title)
                formatDate(date)?.let {
                    Text(text = it, fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}
