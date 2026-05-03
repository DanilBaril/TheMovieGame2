# TheMovieGame — MIP-3

## Purpose
Android game where the user guesses whether the second movie has a higher or lower
rating than the first. The game continues as long as the user guesses correctly.
When the user guesses wrong, the game ends showing the final score with a replay button.

This is the MIP-3 version of the project, refactored into a multi-module architecture
with a shared `:core` module consumed by two separate UI modules: `:app-xml` (original
XML-based interface) and `:app-compose` (new Jetpack Compose interface).

## API Used
https://www.themoviedb.org/api

## Project Structure
```
TheMovieGame/
├── core/            # Shared data layer (models, API, repository)
├── app-xml/         # Original XML-based Android app
├── app-compose/     # New Jetpack Compose Android app
└── docs/            # Markdown specifications
```

## Module Dependencies
```
:app-xml     ──▶ :core
:app-compose ──▶ :core
```

## How to Run
1. Clone the repository
2. Open the project in Android Studio
3. Select either `app-xml` or `app-compose` as the run configuration
4. Run on an emulator or physical device

## Screenshots
![Screenshot1](screenshots/Screenshot1.png)
![Screenshot2](screenshots/Screenshot2.png)
