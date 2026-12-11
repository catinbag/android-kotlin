package org.demo.androidkotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/** Small Views host: it only sets up the navigation graph. */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
