# Navigation

## :app-xml
```
MainActivity (Game Screen)
        │
        │ wrong guess → Intent
        ▼
GameOverActivity (Game Over Screen)
        │
        │ replay button → finish() + restart MainActivity
        ▼
MainActivity (Game Screen)
```
Navigation is handled via Android Intents between Activities.
The final score is passed to GameOverActivity via Intent extras.

## :app-compose
```
GameScreen (composable)
        │
        │ isGameOver == true
        ▼
GameOverScreen (composable)
        │
        │ onReplay callback
        ▼
GameScreen (composable)
```
Navigation is handled via state in the ViewModel (isGameOver flag).
No separate Activity — everything is in MainActivity with Compose.
