package org.demo.kotlin.compose

import android.os.Bundle
import android.view.View
import android.widget.RadioGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

/**
 * Catalog screen. The fragment wires the shared ViewModel into the Compose screen.
 * Favorite toggling goes to the ViewModel; navigation is performed by the app module
 * through the onMovieSelected callback.
 */
open class MovieListFragment : Fragment(R.layout.fragment_movie_list) {

    private val viewModel: MoviesViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val composeView = view.findViewById<ComposeView>(R.id.compose_screen)
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        composeView.setContent {
            MaterialTheme {
                MovieListScreen(
                    movies = viewModel.catalogMovies,
                    favoriteIds = viewModel.favoriteIds,
                    onMovieClick = { movieId -> onMovieSelected(movieId) },
                    onFavoriteToggle = { movieId -> viewModel.toggleFavorite(movieId) },
                )
            }
        }

        val thresholdGroup = view.findViewById<RadioGroup>(R.id.threshold_group)
        thresholdGroup.check(
            when (viewModel.minYear) {
                null -> R.id.threshold_all
                2018 -> R.id.threshold_2018
                else -> R.id.threshold_2020
            }
        )
        thresholdGroup.setOnCheckedChangeListener { _, checkedId ->
            viewModel.setYearThreshold(
                when (checkedId) {
                    R.id.threshold_2018 -> 2018
                    R.id.threshold_2020 -> 2020
                    else -> null
                }
            )
        }
    }

    /** The app module overrides this to perform the transition to the details screen. */
    open fun onMovieSelected(movieId: Long) {}
}
