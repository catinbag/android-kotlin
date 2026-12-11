package org.demo.kotlin.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.demo.kotlin.core.model.Movie

/** Details screen: the summary with the fallback text, the genre, the rating and the favorite action. */
@Composable
fun MovieDetailsScreen(
    movie: Movie,
    isFavorite: Boolean,
    onFavoriteToggle: (Long) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        MovieSummary(movie = movie)
        Text(text = "Жанр: ${movie.genre.title}")
        Text(text = "Рейтинг: ${movie.rating}")
        FavoriteButton(
            isFavorite = isFavorite,
            onClick = { onFavoriteToggle(movie.id) },
        )
    }
}

/** Safety screen for an unknown movieId argument. */
@Composable
fun MovieNotFoundScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = "Фильм не найден")
    }
}
