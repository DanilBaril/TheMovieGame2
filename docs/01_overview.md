# Overview

## Application Name
TheMovieGame

## Purpose
A mobile game where the player is shown two movies and must guess which one
has the higher rating on TMDB (The Movie Database). The game continues
indefinitely as long as the player guesses correctly. A wrong guess ends the
game and shows the final score.

## Target Users
Anyone interested in movies who wants a quick, fun trivia experience.

## How the System Works
1. The app fetches random popular movies from the TMDB API.
2. The player sees two movies side by side (poster and title).
3. The player taps Higher or Lower to guess the rating comparison.
4. If correct, the game advances to the next pair.
5. If wrong, the game ends and shows the score.
6. The player can replay from the game over screen.

## MIP-3 Context
This version refactors the original single-module XML app into a clean
multi-module architecture, and adds a brand new Jetpack Compose interface
that consumes the same shared core logic.
