# Features

## Core Features (both :app-xml and :app-compose)
1. Fetch random popular movies from the TMDB API
2. Display two movies with their poster and title
3. Player guesses Higher or Lower for the second movie's rating
4. Score increments on correct guess
5. Game ends on wrong guess
6. Game Over screen shows final score
7. Replay button restarts the game

## :app-xml Specific Features
- XML-based layouts for all screens
- Traditional Activity-based navigation
- ViewBinding for UI interactions

## :app-compose Exclusive Features
- Full Jetpack Compose UI
- Animated movie card transitions using AnimatedVisibility and animateContentSize
  when advancing to the next movie pair
- Dynamic theming: Light and Dark mode support via MaterialTheme
- Smooth score counter animation when score increments
