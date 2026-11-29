package com.example.pokemonapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.SearchView
import android.widget.TextView
import androidx.navigation.findNavController


class PokemonFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_pokemon, container, false)
        val back = view.findViewById<Button>(R.id.back_button)

        // Allows the pokemon fragment to go to the main fragment when the back button is clicked
        back.setOnClickListener {
            view.findNavController()
                .navigate(R.id.action_pokemonFragment_to_mainFragment)
        }

        // Get the search bar
        val search = view.findViewById<SearchView>(R.id.SearchBar)


        search.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(searchQuery: String?): Boolean {
                // Ensures that the search bar has some value entered
                if(searchQuery != null){
                    // trim - removes white space
                    // lowercase - makes the string into lowercase
                    val pokemonName = searchQuery.trim().lowercase()
                }
                else{
                    // Get the Empty text view that is located in the fragment
                    val errorTextView = view.findViewById<TextView>(R.id.ErrorView)

                    // Print the error that is located on strings.xml
                    errorTextView.setText(R.string.empty_error)
                }


                return true
            }

            override fun onQueryTextSubmit(query: String?): Boolean {
                TODO("Not yet implemented")
            }
        })














        return view
    }


}