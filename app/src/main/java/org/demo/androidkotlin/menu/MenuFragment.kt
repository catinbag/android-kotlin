package org.demo.androidkotlin.menu

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.demo.androidkotlin.R

/** Demo menu: five entries, each opens one destination of the graph. */
class MenuFragment : Fragment(R.layout.fragment_menu) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<Button>(R.id.menu_basics).setOnClickListener {
            findNavController().navigate(R.id.action_menu_to_basics)
        }
        view.findViewById<Button>(R.id.menu_features).setOnClickListener {
            findNavController().navigate(R.id.action_menu_to_features)
        }
        view.findViewById<Button>(R.id.menu_compose).setOnClickListener {
            findNavController().navigate(R.id.action_menu_to_compose_demo)
        }
        view.findViewById<Button>(R.id.menu_movies).setOnClickListener {
            findNavController().navigate(R.id.action_menu_to_movie_list)
        }
        view.findViewById<Button>(R.id.menu_favorites).setOnClickListener {
            findNavController().navigate(R.id.action_menu_to_favorites)
        }
    }
}
