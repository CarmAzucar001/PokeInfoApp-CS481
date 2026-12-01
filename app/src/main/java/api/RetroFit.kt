//Retrofit client
package api
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitInstance {
    //RetroFit setup for using the API

    // Get the base url of the API
    private const val BASE_URL = "https://pokeapi.co/api/v2/"

    // Retrofit to hold the build for the api
    val api: ApiService by lazy {

        // Build the URL/API reference call to use
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}