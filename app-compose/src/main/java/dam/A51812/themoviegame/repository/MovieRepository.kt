package dam.A51812.themoviegame.repository

import dam.A51812.themoviegame.api.ApiService
import dam.A51812.themoviegame.model.Movie

class MovieRepository {
    private val apiService = ApiService()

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
