package dam.A51812.themoviegame.core.repository

import dam.A51812.themoviegame.core.api.ApiService
import dam.A51812.themoviegame.core.model.Movie

class MovieRepository(private val apiKey: String) {
    private val apiService = ApiService(apiKey)

    fun getShuffledMovies(): List<Movie> {
        val allMovies = mutableListOf<Movie>()
        for (page in 1..4) {
            val response = apiService.fetchPopularMovies(page)
            if (response != null) {
                allMovies.addAll(response.results)
            }
        }
        return allMovies.shuffled()
    }
}
