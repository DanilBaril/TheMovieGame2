# Refactoring Plan

## What Was Moved
The following components were extracted from the original single-module `app` into the new `:core` module:
- `model/Movie.kt` and `model/MovieResponse.kt`
- `api/ApiService.kt`
- `repository/MovieRepository.kt`

## Why It Was Moved
1. **Separation of Concerns**: The UI should not be responsible for network calls, parsing JSON, or shuffling data. Extracting these components into a dedicated data layer ensures that the application's core logic remains decoupled from the Android UI framework.
2. **Code Reusability**: By moving the models, API service, and repository into a shared Android Library, we successfully reused 100% of the data layer across both the `:app-xml` and `:app-compose` modules without duplicating a single line of data-fetching code.
3. **Scalability**: A multi-module structure significantly speeds up build times and enforces strict boundary rules (e.g., `:core` cannot accidentally import a Compose UI component), preventing tightly coupled legacy code.

## Additional Fixes
- **Decoupled BuildConfig**: The original `ApiService` directly accessed `app.BuildConfig.TMDB_API_KEY`. This was refactored so that the `apiKey` is injected via the `ApiService` and `MovieRepository` constructors. The UI modules are now responsible for passing the key down to the `:core` module.
