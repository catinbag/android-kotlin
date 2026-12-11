package org.demo.kotlin.compose

import android.os.Bundle
import android.view.View
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

/**
 * Favorites screen. The shared ViewModel provides the selected movies;
 * navigation is performed by the app module through the onMovieSelected callback.
 */
open class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private val viewModel: MoviesViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val composeView = view.findViewById<ComposeView>(R.id.compose_screen)
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        composeView.setContent {
            MaterialTheme {
                FavoritesScreen(
                    movies = viewModel.favoriteMovies,
                    favoriteIds = viewModel.favoriteIds,
                    onMovieClick = { movieId -> onMovieSelected(movieId) },
                    onFavoriteToggle = { movieId -> viewModel.toggleFavorite(movieId) },
                )
            }
        }
    }

    /** The app module overrides this to perform the transition to the details screen. */
    open fun onMovieSelected(movieId: Long) {}
}
