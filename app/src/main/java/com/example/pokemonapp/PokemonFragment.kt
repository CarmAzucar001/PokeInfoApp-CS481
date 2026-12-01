package com.example.pokemonapp

import api.RetrofitInstance
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.SearchView
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import kotlinx.coroutines.launch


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

        //Get the text view that will hold the pokemon name
        val pokemonNameTextView = view.findViewById<TextView>(R.id.pokemonName)


        search.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(searchQuery: String?): Boolean {
                // Ensures that the search bar has some value entered

                if(searchQuery != null) {

                    // trim - removes white space
                    // toIntOrNull - Turns the result into an int if needed
                    val pokemonId = searchQuery.trim().toIntOrNull()

                    lifecycleScope.launch {
                        try {
                            //Response from the api holding the pokemon information
                            val pokemonInfo = RetrofitInstance.api.getPokemonById(pokemonId)

                            // Print the name of the pokemon returned from the api
                            pokemonNameTextView.text = pokemonInfo.name

                        }catch(e: Exception){
                            println("Failed to reach API")
                        }
                    }
                    return true
                }


                // Get the Empty text view that is located in the fragment
                val errorTextView = view.findViewById<TextView>(R.id.ErrorView)
                // Print the error that is located on strings.xml
                errorTextView.setText(R.string.empty_error)

                return false
            }

            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }
        })

        return view
    }


}