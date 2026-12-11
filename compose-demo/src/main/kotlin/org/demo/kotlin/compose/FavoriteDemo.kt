package org.demo.kotlin.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.demo.kotlin.core.data.Movies
import org.demo.kotlin.core.model.Movie

// Slide 10.4: one local favorite flag.
// rememberSaveable(movie.id) keys the flag to the movie, mutableStateOf makes it observable,
// by delegates the read and the write.
@Composable
fun FavoriteDemo(movie: Movie) {
    var isFavorite by rememberSaveable(movie.id) {
        mutableStateOf(false)
    }
    MovieCard(
        movie = movie,
        isFavorite = isFavorite,
        onFavoriteClick = { isFavorite = !isFavorite },
    )
}

/**
 * Screen of the isolated components demo.
 * The flag here is local: it does not change the catalog favorites.
 * The switcher shows the same MovieCard with another movie (reserve 10.R).
 */
@Composable
fun FavoriteDemoScreen(initialMovieId: Long) {
    var movieId by rememberSaveable { mutableStateOf(initialMovieId) }
    Column(modifier = Modifier.padding(16.dp)) {
        FavoriteDemo(movie = Movies.find(movieId))
        Row(modifier = Modifier.padding(top = 16.dp)) {
            TextButton(onClick = { movieId = Movies.radioBeacon.id }) {
                Text(text = "Радиомаяк")
            }
            TextButton(onClick = { movieId = Movies.nightArchive.id }) {
                Text(text = "Ночной архив")
            }
        }
    }
}
