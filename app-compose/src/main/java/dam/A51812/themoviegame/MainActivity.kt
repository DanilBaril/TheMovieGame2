package dam.A51812.themoviegame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import dam.A51812.themoviegame.ui.GameOverScreen
import dam.A51812.themoviegame.ui.GameScreen
import dam.A51812.themoviegame.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val gameState by viewModel.gameState.collectAsState()

                    if (gameState.isGameOver) {
                        GameOverScreen(
                            score = gameState.score,
                            onReplayClick = { viewModel.restartGame() }
                        )
                    } else {
                        GameScreen(
                            gameState = gameState,
                            onHigherClick = { viewModel.onHigherGuess() },
                            onLowerClick = { viewModel.onLowerGuess() }
                        )
                    }
                }
            }
        }
    }
}