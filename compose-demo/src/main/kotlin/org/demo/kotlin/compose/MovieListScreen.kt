package org.demo.kotlin.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.demo.kotlin.core.model.Movie

// Slide 10.5: LazyColumn builds rows on demand; the movie id is the stable item key.
// Import of items: androidx.compose.foundation.lazy.items.
@Composable
fun MovieListScreen(
    movies: List<Movie>,
    favoriteIds: Set<Long>,
    onMovieClick: (Long) -> Unit,
    onFavoriteToggle: (Long) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(movies, key = { movie -> movie.id }) { movie ->
            MovieCard(
                movie = movie,
                isFavorite = movie.id in favoriteIds,
                onFavoriteClick = { onFavoriteToggle(movie.id) },
                onCardClick = { onMovieClick(movie.id) },
            )
        }
    }
}

/** Favorites screen: only the selected movies, with a clear empty state. */
@Composable
fun FavoritesScreen(
    movies: List<Movie>,
    favoriteIds: Set<Long>,
    onMovieClick: (Long) -> Unit,
    onFavoriteToggle: (Long) -> Unit,
) {
    if (movies.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = "В избранном пока нет фильмов")
        }
    } else {
        MovieListScreen(
            movies = movies,
            favoriteIds = favoriteIds,
            onMovieClick = onMovieClick,
            onFavoriteToggle = onFavoriteToggle,
        )
    }
}
