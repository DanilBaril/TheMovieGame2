# Implementation Plan

## Starting Point
The project is a single-module Android app (`app`) with:
- `api/ApiService.kt` — Retrofit service for TMDB
- `model/Movie.kt`, `model/MovieResponse.kt` — data classes
- `repository/MovieRepository.kt` — data access
- `viewmodel/` — game ViewModel(s)
- `MainActivity.kt`, `GameOverActivity.kt` — XML-based screens
- All XML layouts and resources in `res/`

---

## Step 1 — Create the multi-module project structure
Create two new modules inside the existing Android Studio project:
- `:core` — type: Android Library
- `:app-xml` — type: Android Application (Empty Views Activity)

The existing `app` module will become `:app-compose`.

Update `settings.gradle.kts` to include all three modules:
```kotlin
include(":core")
include(":app-xml")
include(":app-compose") // or ":app" if kept as is
```

---

## Step 2 — Set up `:core` build.gradle.kts
Add to `:core/build.gradle.kts`:
- Retrofit dependency
- Gson converter dependency
- Kotlin coroutines dependency
- No Android UI dependencies

---

## Step 3 — Move data layer to `:core`
Move the following files into `:core` under package `dam.A51812.themoviegame.core`:
- `model/Movie.kt`
- `model/MovieResponse.kt`
- `api/ApiService.kt`
- `repository/MovieRepository.kt`

Update package declarations in each file accordingly.

---

## Step 4 — Set up `:app-xml` build.gradle.kts
Add to `:app-xml/build.gradle.kts`:
- `implementation(project(":core"))`
- Retrofit (for the Retrofit instance, if not in core)
- Glide or Coil for image loading
- ViewModel and LiveData dependencies

---

## Step 5 — Refactor `:app-xml`
Copy from the original `app` module into `:app-xml`:
- `viewmodel/GameViewModel.kt` — update imports to use `:core` classes
- `MainActivity.kt` — update imports
- `GameOverActivity.kt` — update imports
- All `res/` files (layouts, drawables, strings, themes)
- `AndroidManifest.xml`

Remove any duplicated model, API, or repository code that now lives in `:core`.

---

## Step 6 — Set up `:app-compose` build.gradle.kts
Add to `:app-compose/build.gradle.kts`:
- `implementation(project(":core"))`
- Jetpack Compose BOM and dependencies
- Coil for image loading in Compose
- ViewModel Compose dependency
- Kotlin coroutines

---

## Step 7 — Build `:app-compose` UI
Create the following files in `:app-compose`:

### `GameViewModel.kt`
- Same game logic as `:app-xml` ViewModel
- Exposes `StateFlow<GameState>` instead of LiveData

### `GameState.kt`
```kotlin
data class GameState(
    val movieA: Movie,
    val movieB: Movie,
    val score: Int,
    val isGameOver: Boolean
)
```

### `ui/GameScreen.kt`
- `GameScreen` composable: shows two MovieCards and Higher/Lower buttons
- `MovieCard` composable: shows poster, title, and optionally rating
- `HigherLowerButtons` composable: two buttons side by side
- `ScoreDisplay` composable: current score

### `ui/GameOverScreen.kt`
- Shows final score
- Replay button that calls `viewModel.resetGame()`

### `MainActivity.kt`
- Sets content to `GameScreen` or `GameOverScreen` based on ViewModel state

---

## Step 8 — Add exclusive Compose feature: animated card transitions
In `GameScreen.kt`, wrap the movie cards with `AnimatedVisibility`.
When the player answers correctly and the next movie pair loads:
- The old Movie B card slides out
- The new Movie B card slides in using `slideInHorizontally` and `slideOutHorizontally`
- The score counter animates using `animateIntAsState`

---

## Step 9 — Verify both apps build and run correctly
- Run `:app-xml` on emulator — verify full game loop works
- Run `:app-compose` on emulator — verify full game loop works
- Verify both consume the same `:core` module with no duplicated data code

---

## Step 10 — Final documentation
- Update `README.md` with final screenshots
- Add module dependency diagram
- Write UI Contract (how each app uses `:core`)
- Write Refactoring Plan (what was moved and why)
