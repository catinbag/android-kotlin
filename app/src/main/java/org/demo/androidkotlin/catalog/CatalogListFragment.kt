package org.demo.androidkotlin.catalog

import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import org.demo.androidkotlin.R
import org.demo.kotlin.compose.MovieListFragment

/** The app module performs the transition to the details screen with the movieId argument. */
class CatalogListFragment : MovieListFragment() {

    override fun onMovieSelected(movieId: Long) {
        findNavController().navigate(
            R.id.action_movie_list_to_movie_details,
            bundleOf("movieId" to movieId),
        )
    }
}
