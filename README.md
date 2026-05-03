# TheMovieGame — MIP-3

## Purpose
Android game where the user guesses whether the second movie has a higher or lower
rating than the first. The game continues as long as the user guesses correctly.
When the user guesses wrong, the game ends showing the final score with a replay button.

This is the MIP-3 version of the project, completely refactored into a clean multi-module architecture
with a shared `:core` module consumed by two separate, independent UI modules: 
- `:app-xml` (original XML-based interface)
- `:app-compose` (new, modern Jetpack Compose interface featuring animated transitions).

## API Used
https://www.themoviedb.org/api

## Project Structure
```text
TheMovieGame/
├── core/            # Shared data layer (Movie models, ApiService, MovieRepository)
├── app-xml/         # Original XML-based Android app (LiveData, Activity intents)
├── app-compose/     # New Jetpack Compose Android app (StateFlow, AnimatedContent)
└── docs/            # Markdown specifications and final documentation
```

## Module Dependencies
```text
       ┌───────────────┐
       │    :core      │
       └───────▲───────┘
               │
        ┌──────┴──────┐
┌───────┴──────┐ ┌────┴─────────┐
│  :app-xml    │ │ :app-compose │
└──────────────┘ └──────────────┘
```

## How to Run
1. Clone the repository
2. Add your `tmdb_api_key="YOUR_API_KEY"` to the `local.properties` file in the root directory.
3. Open the project in Android Studio
4. Select either `app-xml` or `app-compose` as the run configuration
5. Run on an emulator or physical device

## Documentation
Refer to the `docs/` folder for architectural blueprints, the UI Contract, and the Refactoring Plan.

## Screenshots
![Screenshot1](screenshots/Screenshot1.png)
![Screenshot2](screenshots/Screenshot2.png)
