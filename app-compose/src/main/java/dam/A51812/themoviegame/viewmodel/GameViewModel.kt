package dam.A51812.themoviegame.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dam.A51812.themoviegame.BuildConfig
import dam.A51812.themoviegame.GameState
import dam.A51812.themoviegame.core.model.Movie
import dam.A51812.themoviegame.core.repository.MovieRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MovieRepository(BuildConfig.TMDB_API_KEY)

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private var allMovies = mutableListOf<Movie>()

    init {
        restartGame()
    }

    fun fetchMovies() {
        _gameState.update { it.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            try {
                val movies = withContext(Dispatchers.IO) {
                    repository.getShuffledMovies()
                }
                if (movies.isEmpty()) {
                    _gameState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Failed to fetch movies. Check API key or internet connection."
                        )
                    }
                } else {
                    allMovies = movies.toMutableList()
                    if (allMovies.size >= 2) {
                        _gameState.update {
                            it.copy(
                                isLoading = false,
                                movieA = allMovies.removeAt(0),
                                movieB = allMovies.removeAt(0)
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                _gameState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "An error occurred: ${e.message}"
                    )
                }
            }
        }
    }

    fun onHigherGuess() {
        val state = _gameState.value
        val movieA = state.movieA ?: return
        val movieB = state.movieB ?: return

        if (movieB.vote_average >= movieA.vote_average) {
            _gameState.update { it.copy(score = it.score + 1) }
            nextRound()
        } else {
            _gameState.update { it.copy(isGameOver = true) }
        }
    }

    fun onLowerGuess() {
        val state = _gameState.value
        val movieA = state.movieA ?: return
        val movieB = state.movieB ?: return

        if (movieB.vote_average <= movieA.vote_average) {
            _gameState.update { it.copy(score = it.score + 1) }
            nextRound()
        } else {
            _gameState.update { it.copy(isGameOver = true) }
        }
    }

    private fun nextRound() {
        if (allMovies.isNotEmpty()) {
            _gameState.update {
                it.copy(
                    movieA = it.movieB,
                    movieB = allMovies.removeAt(0)
                )
            }
        } else {
            fetchMovies()
        }
    }

    fun restartGame() {
        _gameState.value = GameState()
        allMovies.clear()
        fetchMovies()
    }
}
