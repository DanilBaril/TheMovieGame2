# Screens

## Screen 1: Game Screen (Main)

### :app-xml
Components:
- Movie poster (ImageView) for Movie A
- Movie title and rating (TextView) for Movie A
- Movie poster (ImageView) for Movie B — rating hidden
- Movie title (TextView) for Movie B
- "Higher" button
- "Lower" button
- Current score display (TextView)

### :app-compose
Components:
- MovieCard composable for Movie A (poster, title, rating visible)
- MovieCard composable for Movie B (poster, title, rating hidden)
- Row with HigherButton and LowerButton composables
- Score display with animated counter
- Animated transition between movie pairs (AnimatedVisibility)

---

## Screen 2: Game Over Screen

### :app-xml
Components:
- "Game Over" title (TextView)
- Final score display (TextView)
- Replay button (Button)

### :app-compose
Components:
- GameOverScreen composable
- Animated score reveal
- Replay button
- Navigation back to Game Screen on replay
