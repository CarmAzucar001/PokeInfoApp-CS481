package com.example.pokemonapp

import android.graphics.BitmapFactory
import api.RetrofitInstance
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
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
        //Get the empty image view that will display the pokemon sprite
        val pokemonSpriteImageView = view.findViewById<ImageView>(R.id.pokemonSprite)
        // Get the Empty text view that is located in the fragment
        val errorTextView = view.findViewById<TextView>(R.id.ErrorView)

        // Text listener to get the user input from the SearchView we are using
        search.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(searchQuery: String?): Boolean {
            return true
            }

            override fun onQueryTextSubmit(query: String?): Boolean {
                // Ensures that the search bar has some value entered

                // trim - removes white space
                val pokemonResult = query?.trim()

                if(pokemonResult.isNullOrEmpty()){
                    // Print the error that is located on strings.xml
                    errorTextView.setText(R.string.empty_error)
                }

                lifecycleScope.launch {
                    try {
                        //Clear the Error
                        errorTextView.setText(R.string.empty_space)

                        //Response from the api holding the pokemon information
                        val pokemonInfo = RetrofitInstance.api.getPokemonByIdorName(pokemonResult)

                        //Store the Pokemon ID to use to search for the sprite
                        val pokemonId = pokemonInfo.id

                        //Stay within a certain range of pokemon
                        if(pokemonId in 1..<387){
                            // Build the image that we will search from the sprites file
                            val image = "$pokemonId.png"

                            //Open the folder holding the sprites
                            val inputStream = context?.assets?.open("pokemon_sprites/sprites/$image")

                            //Use bitmap to display the image from the sprite folder
                            val bitmap = BitmapFactory.decodeStream(inputStream)

                            // Display the image by using the image view we found earlier
                            pokemonSpriteImageView.setImageBitmap(bitmap)
                            // Print the name of the pokemon returned from the api
                            pokemonNameTextView.text = pokemonInfo.name
                        }else{
                            errorTextView.setText(R.string.range_error)
                            pokemonNameTextView.setText(R.string.empty_space)
                            pokemonSpriteImageView.setImageResource(0)
                        }


                    }catch(e: Exception){
                        println("Failed to reach API")
                    }
                }

                return false
            }

        })
        return view
    }
}