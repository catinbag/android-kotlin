package org.demo.androidkotlin.examples

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import org.demo.androidkotlin.R
import org.demo.kotlin.core.data.Movies
import org.demo.kotlin.features.LazyDemoOwner
import org.demo.kotlin.features.copyDemo
import org.demo.kotlin.features.javaMovieDemo
import org.demo.kotlin.features.label

/**
 * Results screen for the Kotlin features examples.
 * The lazy journal is kept here; the module only reports the creation event.
 */
class KotlinFeaturesFragment : Fragment(R.layout.fragment_kotlin_features) {

    private var owner: LazyDemoOwner? = null
    private val journal = mutableListOf<String>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val exampleGroup = view.findViewById<RadioGroup>(R.id.features_example_group)
        val result = view.findViewById<TextView>(R.id.features_result)
        val resetButton = view.findViewById<Button>(R.id.lazy_reset)

        fun showResult() {
            result.text = when (exampleGroup.checkedRadioButtonId) {
                R.id.example_copy -> {
                    val value = copyDemo()
                    "Исходное состояние: isFavorite = ${value.original.isFavorite}\n" +
                        "Копия: isFavorite = ${value.updated.isFavorite}"
                }
                R.id.example_lazy -> journal.joinToString("\n")
                R.id.example_java -> javaMovieDemo().joinToString("\n")
                else -> Movies.radioBeacon.label()
            }
        }

        fun readLazyMovie() {
            val before = journal.size
            val current = owner ?: LazyDemoOwner { journal.add("Создан объект фильма") }
                .also { owner = it }
            current.movie
            current.movie
            if (journal.size == before) {
                journal.add("Значение готово: создания не было")
            }
            showResult()
        }

        exampleGroup.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.example_lazy) {
                readLazyMovie()
            } else {
                showResult()
            }
        }

        resetButton.setOnClickListener {
            owner = null
            journal.clear()
            journal.add("Владелец сброшен")
            showResult()
        }

        showResult()
    }
}
