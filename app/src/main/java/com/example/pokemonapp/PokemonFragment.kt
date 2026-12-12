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

    //Variable to old the image views
    //Counter to keep track of the index
    private var counter:Int = 0
    private lateinit var pokemonFirstIcon: ImageView
    private lateinit var pokemonSecondIcon: ImageView

    //Missing the target to the container


    //Function that will move the view to the next image by using a counter
    private fun nxtImage(imageId: String){
        // List to hold all of the containers we will use
        val containers = listOf(pokemonFirstIcon,pokemonSecondIcon)

        if(counter < containers.size){
            containers[counter].loadAsset("pokemon_sprites/box_icons/$imageId")
            counter ++
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_pokemon, container, false)
        val back = view.findViewById<Button>(R.id.back_button)
        counter = 0

        // Allows the pokemon fragment to go to the main fragment when the back button is clicked
        back.setOnClickListener {
            view.findNavController()
                .navigate(R.id.action_pokemonFragment_to_mainFragment)
        }

        // <-------------------------------------- Retrieve every container ----------------------------->
        // Get the search bar
        val search = view.findViewById<SearchView>(R.id.SearchBar)
        //Get the text view that will hold the pokemon name
        val pokemonNameTextView = view.findViewById<TextView>(R.id.pokemonName)
        //Get the empty image view that will display the pokemon sprite
        val pokemonSpriteImageView = view.findViewById<ImageView>(R.id.pokemonSprite)
        //Get the empty shiny image view to hold the shiny sprite
        val pokemonShinyImageView = view.findViewById<ImageView>(R.id.pokemonShinySprite)
        //Get the experience container to display the base experience
        val baseExpTextView = view.findViewById<TextView>(R.id.experience_gained)
        //Get the weight container
        val weightTextView = view.findViewById<TextView>(R.id.pokemon_height)

        //Get the height container
        val heightTextView = view.findViewById<TextView>(R.id.pokemon_weight)


        // <-------------------------------------- Retrieve every container end ----------------------------->

        pokemonFirstIcon = view.findViewById<ImageView>(R.id.first_row_first_icon)
        pokemonSecondIcon = view.findViewById<ImageView>(R.id.first_row_second_icon)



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
                        counter = 0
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

                            //Open the folder containing the menu icons for the pokemon
                            val menuIconStream = context?.assets?.open("pokemon_sprites/box_icons/$image")


                            // Display the image by using the image view we found earlier
                            pokemonSpriteImageView.loadAsset("pokemon_sprites/sprites/$image")

                            // Display the image of the shiny pokemon
                            pokemonShinyImageView.loadAsset("pokemon_sprites/shiny_sprites/$image")


                            // Print the name of the pokemon returned from the api
                            pokemonNameTextView.text = pokemonInfo.name.uppercase()
                            //Print the height of the pokemon returned
                            heightTextView.text = pokemonInfo.height


                            //Print the weight of the pokemon returned in Kilograms

                            weightTextView.text = pokemonInfo.weight.toString()


                            //Print the experience of the pokemon returned
                            baseExpTextView.text = pokemonInfo.base_experience


                            nxtImage(image)


                        }else{
                            // Change the Error View to show the corresponding range error
                            errorTextView.setText(R.string.range_error)

                            // Clear the previous pokemon options
                            pokemonNameTextView.setText(R.string.empty_space)
                            pokemonSpriteImageView.setImageResource(0)
                            pokemonShinyImageView.setImageResource(0)
                            heightTextView.setText(R.string.empty_space)
                            weightTextView.setText(R.string.empty_space)
                            baseExpTextView.setText(R.string.empty_space)
                        }


                    }catch(e: Exception){
                        android.util.Log.e("PokemonFragment", "Search failed", e)
                        android.util.Log.e("PokemonFragment", "REASON: $e")
                        errorTextView.text = e.toString()   // temporary: shows the error on screen
                    }
                }

                return false
            }
        })
        return view
    }
}

private fun ImageView.loadAsset(path: String) {
    context.assets.open(path).use { stream ->
        setImageBitmap(BitmapFactory.decodeStream(stream))
    }
}

