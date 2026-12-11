package org.demo.androidkotlin.catalog

import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import org.demo.androidkotlin.R
import org.demo.kotlin.compose.FavoritesFragment

/** The app module performs the transition to the details screen from the favorites list. */
class CatalogFavoritesFragment : FavoritesFragment() {

    override fun onMovieSelected(movieId: Long) {
        findNavController().navigate(
            R.id.action_favorites_to_movie_details,
            bundleOf("movieId" to movieId),
        )
    }
}
