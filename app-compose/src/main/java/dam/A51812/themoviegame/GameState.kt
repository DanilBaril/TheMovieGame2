package dam.A51812.themoviegame

import dam.A51812.themoviegame.core.model.Movie

data class GameState(
    val movieA: Movie? = null,
    val movieB: Movie? = null,
    val score: Int = 0,
    val isGameOver: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
