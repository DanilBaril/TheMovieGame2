# Architecture

## Pattern
MVVM (Model — View — ViewModel)

## Module Structure
```
:core
  └── data/
        ├── model/
        │     ├── Movie.kt
        │     └── MovieResponse.kt
        ├── api/
        │     └── ApiService.kt        (Retrofit interface for TMDB)
        └── repository/
              └── MovieRepository.kt   (fetches and exposes movie data)

:app-xml
  └── (consumes :core)
        ├── viewmodel/
        │     └── GameViewModel.kt     (game logic, uses MovieRepository)
        ├── MainActivity.kt            (XML game screen)
        ├── GameOverActivity.kt        (XML game over screen)
        └── res/                       (layouts, drawables, strings)

:app-compose
  └── (consumes :core)
        ├── viewmodel/
        │     └── GameViewModel.kt     (same game logic, StateFlow)
        ├── ui/
        │     ├── GameScreen.kt        (Compose game screen)
        │     ├── GameOverScreen.kt    (Compose game over screen)
        │     └── components/
        │           ├── MovieCard.kt
        │           ├── HigherLowerButtons.kt
        │           └── ScoreDisplay.kt
        └── MainActivity.kt            (hosts Compose content)
```

## Module Dependency Diagram
```
:app-xml     ──▶ :core
:app-compose ──▶ :core
```
`:core` has no dependency on any UI module.

## Data Flow
```
TMDB API
   │
   ▼
ApiService (Retrofit)
   │
   ▼
MovieRepository (:core)
   │
   ▼
GameViewModel (per app module)
   │
   ▼
UI (XML or Compose)
```

## Key Principles
- `:core` is pure Kotlin/Android Library with no UI code.
- Each app module has its own ViewModel that depends on `MovieRepository` from `:core`.
- UI observes ViewModel state only — no direct API calls from UI.
- Unidirectional data flow: UI sends events → ViewModel updates state → UI recomposes/updates.
