# UI Contract

This document describes how the UI modules (`:app-xml` and `:app-compose`) interact with the `:core` data layer.

## Shared Principles
1. **Unidirectional Data Flow**: The UI observes state from the ViewModel and sends user events to the ViewModel.
2. **No Direct API Calls**: The UI never directly instantiates or calls `ApiService`.
3. **API Key Injection**: The API key is securely injected into the `MovieRepository` from the application's `BuildConfig`, keeping the `:core` module agnostic to app-specific credentials.

## Classes Imported from `:core`
Both UI modules import the following core classes:
- `dam.A51812.themoviegame.core.model.Movie` — Data class representing a TMDB movie.
- `dam.A51812.themoviegame.core.repository.MovieRepository` — Repository class providing shuffled movie lists.

## `:app-xml` Interaction
- **ViewModel**: Uses `dam.A51812.themoviegame.viewmodel.GameViewModel` mapped to the Android ViewModel lifecycle.
- **Data State**: Exposes state using `MutableLiveData<List<Movie>>`, `MutableLiveData<Int>`, etc.
- **Threading**: Uses standard background `Thread` to invoke `repository.getShuffledMovies()` synchronously.

## `:app-compose` Interaction
- **ViewModel**: Uses `dam.A51812.themoviegame.viewmodel.GameViewModel` integrated with ViewModel Compose.
- **Data State**: Consolidates state into a single `GameState` data class and exposes it using `StateFlow<GameState>`.
- **Threading**: Uses Kotlin Coroutines (`viewModelScope.launch` and `Dispatchers.IO`) to safely invoke `repository.getShuffledMovies()` asynchronously.
