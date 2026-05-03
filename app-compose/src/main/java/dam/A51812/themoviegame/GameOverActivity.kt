package dam.A51812.themoviegame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GameOverActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game_over)

        val tvFinalScore: TextView = findViewById(R.id.tvFinalScore)
        val btnPlayAgain: Button = findViewById(R.id.btnPlayAgain)

        val score = intent.getIntExtra("FINAL_SCORE", 0)
        tvFinalScore.text = "Final Score: $score"

        btnPlayAgain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
