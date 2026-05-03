# Prompts Log

This file logs the main prompts used with AntiGravity during the MIP-3 development process.

---

## Prompt 1
**Goal:** Create the multi-module project structure (Step 1)

**Prompt used:**
Read all files inside the docs folder and the agents.md file carefully before doing anything.
I have an existing single-module Android project called TheMovieGame. The current structure is:
app/api/ApiService.kt — Retrofit service for TMDB API, app/model/Movie.kt and app/model/MovieResponse.kt — data classes, app/repository/MovieRepository.kt — data access layer, app/viewmodel/ — game ViewModels, app/MainActivity.kt and app/GameOverActivity.kt — XML-based screens, all XML layouts and resources in app/res/.
Follow Step 1 of docs/08_implementation_plan.md only. Do not proceed to any other step.
Create the multi-module project structure by: adding a :core Android Library module, adding an :app-xml Android Application module, keeping the existing app module as :app-compose, updating settings.gradle.kts to include all three modules, showing the build.gradle.kts for each of the three modules with the correct dependencies between them.

**Result:**
Renamed app/ to app-compose/, created core/ and app-xml/ directories, updated settings.gradle.kts to include all three modules, generated basic build.gradle.kts for each module with correct inter-module dependencies.

---

## Prompt 2
**Goal:** Set up :core build.gradle.kts with required dependencies (Step 2)

**Prompt used:**
Good. Now follow Step 2 of docs/08_implementation_plan.md only. Do not proceed to Step 3 yet.
Set up the :core module's build.gradle.kts with all the dependencies it needs: Retrofit, Gson converter, and Kotlin coroutines. Do not add any Android UI dependencies. Show me the complete updated core/build.gradle.kts file.

**Result:**
Added Retrofit 2.9.0, converter-gson, kotlinx-coroutines-core and kotlinx-coroutines-android to core/build.gradle.kts with no UI dependencies.

---

## Prompt 3
**Goal:** Move data layer files into :core (Step 3)

**Prompt used:**
Good. Now follow Step 3 of docs/08_implementation_plan.md only. Do not proceed to Step 4 yet.
Move the following files from the app-compose module into the :core module under the package dam.A51812.themoviegame.core. Show me the complete content of each file after being moved, with the package declarations updated: model/Movie.kt, model/MovieResponse.kt, api/ApiService.kt, repository/MovieRepository.kt.

**Result:**
All four files moved to :core with updated package declarations. Identified that ApiService.kt was still referencing BuildConfig from the app module — required a follow-up fix.

---

## Prompt 4
**Goal:** Fix BuildConfig dependency in :core (bug fix)

**Prompt used:**
Before proceeding to Step 4, there is a problem to fix. ApiService.kt in :core references dam.A51812.themoviegame.BuildConfig from the app-compose module. The :core module cannot depend on any app module.
Fix this by removing the BuildConfig reference from ApiService.kt. Instead, the API key should be passed as a constructor parameter to ApiService, and then passed from MovieRepository's constructor as well. Show me the complete updated ApiService.kt and MovieRepository.kt files.

**Result:**
ApiService and MovieRepository refactored to accept apiKey as a constructor parameter, fully decoupling :core from any app-specific BuildConfig.

---

## Prompt 5
**Goal:** Set up :app-xml build.gradle.kts (Step 4)

**Prompt used:**
Good. Now follow Step 4 of docs/08_implementation_plan.md only. Do not proceed to Step 5 yet.
Set up the :app-xml module's build.gradle.kts with all the dependencies it needs: the :core module, Glide or Picasso for image loading, ViewModel and LiveData. Show me the complete updated app-xml/build.gradle.kts file.

**Result:**
app-xml/build.gradle.kts configured with :core dependency, Picasso 2.8, lifecycle-viewmodel-ktx and lifecycle-livedata-ktx.

---

## Prompt 6
**Goal:** Refactor :app-xml to consume :core (Step 5)

**Prompt used:**
Good. Now follow Step 5 of docs/08_implementation_plan.md only. Do not proceed to Step 6 yet.
Refactor the :app-xml module. Copy the following from the original app-compose module into :app-xml, updating all imports to use the :core package dam.A51812.themoviegame.core: all ViewModel files from viewmodel/, MainActivity.kt, GameOverActivity.kt, all res/ files, AndroidManifest.xml. After copying, remove from each file any model, API, or repository code that now lives in :core. Show me the complete updated content of each Kotlin file with corrected imports.

**Result:**
GameViewModel.kt, MainActivity.kt and GameOverActivity.kt copied into :app-xml with imports updated to reference :core classes. No data layer code duplicated.

---

## Prompt 7
**Goal:** Set up :app-compose build.gradle.kts with Compose dependencies (Step 6)

**Prompt used:**
Good. Now follow Step 6 of docs/08_implementation_plan.md only. Do not proceed to Step 7 yet.
Set up the :app-compose module's build.gradle.kts with all the dependencies it needs: the :core module, Jetpack Compose BOM and UI dependencies, Coil for image loading in Compose, ViewModel Compose dependency, and Kotlin coroutines. Show me the complete updated app-compose/build.gradle.kts file.

**Result:**
app-compose/build.gradle.kts configured with Compose BOM 2024.04.01, Material3, activity-compose, lifecycle-viewmodel-compose, Coil 2.6.0 and coroutines. buildFeatures compose enabled.

---

## Prompt 8
**Goal:** Build full Compose UI for :app-compose (Step 7)

**Prompt used:**
Good. Now follow Step 7 of docs/08_implementation_plan.md only. Do not proceed to Step 8 yet.
Build the :app-compose module UI. Create the following files: GameState.kt, viewmodel/GameViewModel.kt using StateFlow, ui/GameScreen.kt with MovieCard composables, ui/GameOverScreen.kt, MainActivity.kt hosting Compose content. Show me the complete content of each file.

**Result:**
All five files created. GameViewModel uses StateFlow and viewModelScope with coroutines. Navigation handled via isGameOver flag in GameState — no separate Activity needed.

---

## Prompt 9
**Goal:** Add exclusive Compose animated transitions (Step 8)

**Prompt used:**
Good. Now follow Step 8 of docs/08_implementation_plan.md only. Do not proceed to Step 9 yet.
Add the exclusive Compose feature: animated movie card transitions in GameScreen.kt. When the player answers correctly, wrap MovieCard for movieB with AnimatedVisibility using slideInHorizontally and slideOutHorizontally. Animate the score counter using animateIntAsState. Show me the complete updated GameScreen.kt file only.

**Result:**
GameScreen.kt updated with AnimatedContent for movieB transitions (slideInHorizontally/slideOutHorizontally) and animateIntAsState for smooth score counter animation.

---

## Prompt 10
**Goal:** Verify build issues and fix API key placeholder (Step 9)

**Prompt used:**
Good. Now follow Step 9 of docs/08_implementation_plan.md only. Check for import errors, verify INTERNET permission in both manifests, fix the API key placeholder in app-xml GameViewModel.kt using BuildConfig, and list any other issues before attempting to build. Show me all files that need to be updated.

**Result:**
Fixed API key placeholder with BuildConfig.TMDB_API_KEY, added buildConfigField to app-xml/build.gradle.kts, fixed namespace mismatch in app-xml, removed stale GameOverActivity from app-compose manifest.

---

## Prompt 11
**Goal:** Generate final documentation (Step 10)

**Prompt used:**
Good. Now follow Step 10 of docs/08_implementation_plan.md. Generate: a module dependency diagram, a UI Contract describing how each app interacts with :core, a Refactoring Plan explaining what was moved and why, and an updated README.md. Show me each document as a separate markdown file.

**Result:**
Generated docs/09_module_dependency_diagram.md, docs/10_ui_contract.md, docs/11_refactoring_plan.md and updated README.md with final project structure and instructions.

---

## Prompt 12
**Goal:** Fix Kotlin 2.0 Compose Compiler plugin error (build fix)

**Prompt used:**
The build is failing with: "Starting in Kotlin 2.0, the Compose Compiler Gradle plugin is required when compose is enabled." Fix this by adding id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false to the root build.gradle.kts, and applying it in app-compose/build.gradle.kts while removing the composeOptions block. Show me the complete updated files.

**Result:**
Root build.gradle.kts updated with compose compiler plugin. app-compose/build.gradle.kts updated to apply the plugin and remove the deprecated composeOptions block.

---

## Prompt 13
**Goal:** Fix duplicate Kotlin extension error in :app-xml and :core (build fix)

**Prompt used:**
The build is failing with: "Cannot add extension with name 'kotlin', as there is an extension already registered with that name" in app-xml/build.gradle.kts. Fix this by using alias(libs.plugins.kotlin.android) from libs.versions.toml instead of the raw plugin id in both app-xml/build.gradle.kts and core/build.gradle.kts. Show me the complete updated files.

**Result:**
libs.versions.toml updated with missing aliases. Both app-xml/build.gradle.kts and core/build.gradle.kts updated to use alias(libs.plugins.kotlin.android), resolving the duplicate plugin conflict.
