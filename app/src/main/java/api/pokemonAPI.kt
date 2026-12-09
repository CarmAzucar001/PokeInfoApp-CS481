package api
import retrofit2.http.GET
import retrofit2.http.Path

// Class that will handle the API Functions

// This is the data we want to receive from the API
data class pokemonAPI (
    val id: Int, // Will hold the Pokemon ID
    val name:String, // Holds the Pokemon Name
    val weight:String, // Holds the Pokemon weight
    val base_experience: String,//Holds the Base Experience after defeating
    val height:String//Holds the height of the pokemon in meters
)

interface ApiService{

    // Create the Pokemon endpoint for the id
    @GET("pokemon/{name}")
    //Function to get the Pokemon by id
    suspend fun getPokemonByIdorName(
        // Path will replace {id} with the id the user provides
        @Path("name") pokemon:String?)
    :pokemonAPI // Return the data based on the id

}


