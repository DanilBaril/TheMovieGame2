package dam.A51812.themoviegame

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.squareup.picasso.Picasso
import dam.A51812.themoviegame.viewmodel.GameViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: GameViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[GameViewModel::class.java]

        val tvScore = findViewById<TextView>(R.id.tvScore)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val btnHigher = findViewById<Button>(R.id.btnHigher)
        val btnLower = findViewById<Button>(R.id.btnLower)

        val leftPoster = findViewById<ImageView>(R.id.leftMoviePoster)
        val leftTitle = findViewById<TextView>(R.id.leftMovieTitle)
        val leftRating = findViewById<TextView>(R.id.leftMovieRating)

        val rightPoster = findViewById<ImageView>(R.id.rightMoviePoster)
        val rightTitle = findViewById<TextView>(R.id.rightMovieTitle)
        val rightRating = findViewById<TextView>(R.id.rightMovieRating)

        btnHigher.setOnClickListener { viewModel.onHigherGuess() }
        btnLower.setOnClickListener { viewModel.onLowerGuess() }

        viewModel.currentScore.observe(this) { score ->
            tvScore.text = "Score: $score"
        }

        viewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading == true) View.VISIBLE else View.GONE
            btnHigher.isEnabled = isLoading != true
            btnLower.isEnabled = isLoading != true
            if (isLoading == true) {
                leftRating.visibility = View.GONE
                rightRating.visibility = View.GONE
            }
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                Toast.makeText(this, errorMsg, Toast.LENGTH_LONG).show()
            }
        }

        viewModel.movieList.observe(this) { movies ->
            if (movies != null && movies.size >= 2) {
                val left = movies[0]
                val right = movies[1]

                leftTitle.text = left.title
                leftRating.text = left.vote_average.toString()
                leftRating.visibility = View.VISIBLE

                rightTitle.text = right.title
                rightRating.text = right.vote_average.toString()
                rightRating.visibility = View.GONE

                val baseUrl = "https://image.tmdb.org/t/p/w500"
                if (!left.poster_path.isNullOrEmpty()) {
                    Picasso.get().load(baseUrl + left.poster_path).into(leftPoster)
                }
                if (!right.poster_path.isNullOrEmpty()) {
                    Picasso.get().load(baseUrl + right.poster_path).into(rightPoster)
                }
            }
        }

        viewModel.gameOver.observe(this) { isGameOver ->
            if (isGameOver == true) {
                val intent = Intent(this, GameOverActivity::class.java)
                intent.putExtra("FINAL_SCORE", viewModel.currentScore.value ?: 0)
                startActivity(intent)
            }
        }
    }
}