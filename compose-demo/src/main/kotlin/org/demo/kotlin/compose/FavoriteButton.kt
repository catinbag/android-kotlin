package org.demo.kotlin.compose

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

// Slide 10.3: two lambda roles.
// onClick is the action: () -> Unit. The lambda after the argument list describes the button content.
@Composable
fun FavoriteButton(isFavorite: Boolean, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text = if (isFavorite) "Убрать из избранного" else "В избранное")
    }
}
