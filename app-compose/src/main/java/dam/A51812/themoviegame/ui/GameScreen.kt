package dam.A51812.themoviegame.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import dam.A51812.themoviegame.GameState
import dam.A51812.themoviegame.core.model.Movie

@Composable
fun GameScreen(
    gameState: GameState,
    onHigherClick: () -> Unit,
    onLowerClick: () -> Unit
) {
    if (gameState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    if (gameState.errorMessage != null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = gameState.errorMessage, color = MaterialTheme.colorScheme.error)
        }
        return
    }

    val animatedScore by animateIntAsState(
        targetValue = gameState.score,
        label = "score_animation"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Score: $animatedScore",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            gameState.movieA?.let {
                MovieCard(
                    movie = it,
                    showRating = true,
                    modifier = Modifier.weight(1f)
                )
            }
            
            Box(modifier = Modifier.weight(1f)) {
                AnimatedContent(
                    targetState = gameState.movieB,
                    transitionSpec = {
                        slideInHorizontally(initialOffsetX = { fullWidth -> fullWidth }) togetherWith
                                slideOutHorizontally(targetOffsetX = { fullWidth -> -fullWidth })
                    },
                    label = "movieB_transition"
                ) { targetMovieB ->
                    if (targetMovieB != null) {
                        MovieCard(
                            movie = targetMovieB,
                            showRating = false,
                            modifier = Modifier.fillMaxHeight()
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = onHigherClick) {
                Text("Higher")
            }
            Button(onClick = onLowerClick) {
                Text("Lower")
            }
        }
    }
}

@Composable
fun MovieCard(
    movie: Movie,
    showRating: Boolean,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxHeight()) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(8.dp)
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${movie.poster_path}",
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = movie.title,
                fontWeight = FontWeight.Bold,
                maxLines = 2
            )
            if (showRating) {
                Text(
                    text = movie.vote_average.toString(),
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
