package org.demo.androidkotlin.examples

import android.os.Bundle
import android.view.View
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import org.demo.androidkotlin.R
import org.demo.kotlin.basics.basicMovieDemo
import org.demo.kotlin.basics.declarationsDemo
import org.demo.kotlin.basics.descriptionsDemo
import org.demo.kotlin.basics.firstList
import org.demo.kotlin.basics.formattingDemo
import org.demo.kotlin.basics.movieListDemo
import org.demo.kotlin.basics.required.requiredBasicMovieDemo
import org.demo.kotlin.basics.secondList

/**
 * Results screen for the Kotlin basics examples.
 * The teaching functions live in the kotlin-basics module; this screen only shows their results.
 */
class KotlinBasicsFragment : Fragment(R.layout.fragment_kotlin_basics) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val exampleGroup = view.findViewById<RadioGroup>(R.id.basics_example_group)
        val thresholdGroup = view.findViewById<RadioGroup>(R.id.threshold_group)
        val listGroup = view.findViewById<RadioGroup>(R.id.list_group)
        val result = view.findViewById<TextView>(R.id.basics_result)

        fun showResult() {
            val minYear = if (thresholdGroup.checkedRadioButtonId == R.id.threshold_2020) 2020 else 2018
            val movies = if (listGroup.checkedRadioButtonId == R.id.list_second) secondList else firstList
            result.text = when (exampleGroup.checkedRadioButtonId) {
                R.id.example_formatting -> formattingDemo()
                R.id.example_basic_movie -> basicMovieDemo().joinToString("\n")
                R.id.example_basic_movie_required -> requiredBasicMovieDemo().joinToString("\n")
                R.id.example_descriptions -> descriptionsDemo().joinToString("\n")
                R.id.example_list -> {
                    val value = movieListDemo(movies, minYear)
                    value.titles.joinToString("\n") + "\n" + value.labels.joinToString("\n")
                }
                else -> declarationsDemo().joinToString("\n")
            }
        }

        exampleGroup.setOnCheckedChangeListener { _, _ -> showResult() }
        thresholdGroup.setOnCheckedChangeListener { _, _ -> showResult() }
        listGroup.setOnCheckedChangeListener { _, _ -> showResult() }
        showResult()
    }
}
