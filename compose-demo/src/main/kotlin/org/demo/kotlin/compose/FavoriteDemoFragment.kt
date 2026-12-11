package org.demo.kotlin.compose

import android.os.Bundle
import android.view.View
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import org.demo.kotlin.core.data.Movies

/**
 * Host of the isolated FavoriteDemo screen.
 * The ComposeView has a stable id and releases the composition with the View lifecycle.
 */
class FavoriteDemoFragment : Fragment(R.layout.fragment_favorite_demo) {

    private var movieId: Long = Movies.radioBeacon.id

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let { args -> movieId = args.getLong("movieId", movieId) }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val composeView = view.findViewById<ComposeView>(R.id.compose_screen)
        composeView.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
        )
        composeView.setContent {
            MaterialTheme {
                FavoriteDemoScreen(initialMovieId = movieId)
            }
        }
    }
}
