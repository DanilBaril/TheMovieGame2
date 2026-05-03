package dam.A51812.themoviegame.core.api

import com.google.gson.Gson
import dam.A51812.themoviegame.BuildConfig
import dam.A51812.themoviegame.core.model.MovieResponse
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class ApiService {
    companion object {
        fun getUrl(page: Int): String {
            return "https://api.themoviedb.org/3/movie/popular?api_key=${BuildConfig.TMDB_API_KEY}&page=$page"
        }
    }

    fun fetchPopularMovies(page: Int): MovieResponse? {
        var connection: HttpURLConnection? = null
        try {
            val url = URL(getUrl(page))
            connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                val reader = InputStreamReader(connection.inputStream)
                val gson = Gson()
                return gson.fromJson(reader, MovieResponse::class.java)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            connection?.disconnect()
        }
        return null
    }
}
