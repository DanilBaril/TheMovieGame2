# Data Model

All data models live in the `:core` module under `dam.A51812.themoviegame.core.model`.

## Movie
Represents a single movie returned by the TMDB API.

```kotlin
data class Movie(
    val id: Int,
    val title: String,
    val vote_average: Double,
    val poster_path: String?
)
```

## MovieResponse
Wrapper for the TMDB API paginated response.

```kotlin
data class MovieResponse(
    val results: List<Movie>
)
```

## GameState (ViewModel-level, not in :core)
Represents the current state of the game. Lives in each app module's ViewModel.

```kotlin
data class GameState(
    val movieA: Movie,
    val movieB: Movie,
    val score: Int,
    val isGameOver: Boolean
)
```
