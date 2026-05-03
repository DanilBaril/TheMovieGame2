package dam.A51812.themoviegame.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import dam.A51812.themoviegame.core.model.Movie
import dam.A51812.themoviegame.core.repository.MovieRepository

class GameViewModel(application: Application) : AndroidViewModel(application) {

    // Using a placeholder API key for now. It should be passed from a safe place.
    private val repository = MovieRepository("API_KEY_PLACEHOLDER")

    val movieList = MutableLiveData<List<Movie>>()
    val currentScore = MutableLiveData<Int>()
    val gameOver = MutableLiveData<Boolean>()
    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()

    init {
        restartGame()
    }

    fun fetchMovies() {
        isLoading.postValue(true)
        errorMessage.postValue(null)
        Thread {
            val movies = repository.getShuffledMovies()
            if (movies.isEmpty()) {
                errorMessage.postValue("Failed to fetch movies. Check API key or internet connection.")
            } else {
                movieList.postValue(movies)
            }
            isLoading.postValue(false)
        }.start()
    }

    fun onHigherGuess() {
        val currentList = movieList.value ?: return
        if (currentList.size < 2) return

        val leftMovie = currentList[0]
        val rightMovie = currentList[1]

        if (rightMovie.vote_average >= leftMovie.vote_average) {
            currentScore.value = (currentScore.value ?: 0) + 1
            nextRound()
        } else {
            gameOver.value = true
        }
    }

    fun onLowerGuess() {
        val currentList = movieList.value ?: return
        if (currentList.size < 2) return

        val leftMovie = currentList[0]
        val rightMovie = currentList[1]

        if (rightMovie.vote_average <= leftMovie.vote_average) {
            currentScore.value = (currentScore.value ?: 0) + 1
            nextRound()
        } else {
            gameOver.value = true
        }
    }

    fun nextRound() {
        val currentList = movieList.value?.toMutableList() ?: return
        if (currentList.size > 2) {
            currentList.removeAt(0)
            movieList.value = currentList
        } else {
            fetchMovies()
        }
    }

    fun restartGame() {
        currentScore.value = 0
        gameOver.value = false
        movieList.value = emptyList()
        fetchMovies()
    }
}
