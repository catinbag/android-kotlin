package org.demo.kotlin.compose

import android.os.Bundle
import android.view.View
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

/** Details screen. The movie is loaded by the movieId argument of the navigation graph. */
class MovieDetailsFragment : Fragment(R.layout.fragment_movie_details) {

    private val viewModel: MoviesViewModel by activityViewModels()
    private var movieId: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let { args -> movieId = args.getLong("movieId") }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val composeView = view.findViewById<ComposeView>(R.id.compose_screen)
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        composeView.setContent {
            MaterialTheme {
                val movie = viewModel.findById(movieId)
                if (movie == null) {
                    MovieNotFoundScreen()
                } else {
                    MovieDetailsScreen(
                        movie = movie,
                        isFavorite = movie.id in viewModel.favoriteIds,
                        onFavoriteToggle = { id -> viewModel.toggleFavorite(id) },
                    )
                }
            }
        }
    }
}
