package org.demo.kotlin.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.demo.kotlin.basics.displayDescription
import org.demo.kotlin.core.model.Movie
import org.demo.kotlin.features.label

// Slide 10.2: a component reads data through parameters and calls other components in the content lambda.
// Named arguments: text =, modifier =. The lambda after the argument list holds the card content.
@Composable
fun MovieSummary(movie: Movie) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = movie.label())
            Text(text = displayDescription(movie))
        }
    }
}
