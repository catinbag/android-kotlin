package org.demo.androidkotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import org.demo.kotlin.compose.FavoriteDemoFragment

/** Debug helper: opens the Compose components demo directly, without the menu. */
class ComposeDemoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(android.R.id.content, FavoriteDemoFragment())
                .commit()
        }
    }
}
