package org.demo.kotlin.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.demo.kotlin.core.data.Movies
import org.demo.kotlin.core.model.Movie

// Slide 10.3: MovieCard combines MovieSummary and FavoriteButton.
// Data comes in through parameters, actions go out through callbacks.
@Composable
fun MovieCard(
    movie: Movie,
    isFavorite: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onCardClick: () -> Unit = {},
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCardClick() },
    ) {
        MovieSummary(movie = movie)
        FavoriteButton(isFavorite = isFavorite, onClick = onFavoriteClick)
    }
}

// Reserve 10.R: the same component with another movie and another action function.
@Preview(showBackground = true)
@Composable
private fun MovieCardPreview() {
    MaterialTheme {
        MovieCard(
            movie = Movies.radioBeacon,
            isFavorite = false,
            onFavoriteClick = {},
        )
    }
}
