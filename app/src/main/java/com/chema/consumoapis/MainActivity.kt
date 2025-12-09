package com.chema.consumoapis

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private val TAG = "ConsumoAPIs"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etQuery = findViewById<EditText>(R.id.etQuery)
        val btnSearch = findViewById<Button>(R.id.btnSearch)

        btnSearch.setOnClickListener {
            val query = etQuery.text.toString()
            if (query.isNotEmpty()) {
                searchMovie(query)
            }
        }
    }

    /**
     * Configura y crea una instancia de Retrofit. Es una buena práctica
     * centralizar esta configuración en una sola función.
     */
    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://imdb.iamidiotareyoutoo.com") // URL Base para la búsqueda
            .addConverterFactory(GsonConverterFactory.create()) // Conversor de JSON
            .build()
    }

    /**
     * Realiza la llamada a la API en un hilo secundario usando corutinas.
     */
    private fun searchMovie(query: String) {
        CoroutineScope(Dispatchers.IO).launch {
            // Nota: Usamos APIService::class.java ya que así nombramos la interfaz anteriormente
            val call = getRetrofit().create(APIService::class.java).findMovieByTitle(query)
            val response = call.body()
            runOnUiThread {
                if (call.isSuccessful) {
                    val movies = response?.description
                    if (!movies.isNullOrEmpty()) {
                        val movie = movies[0]
                        
                        // Mostrar datos en los TextViews
                        findViewById<TextView>(R.id.tvTitle).text = "Título: ${movie.title}"
                        findViewById<TextView>(R.id.tvYear).text = "Año: ${movie.year}"
                        findViewById<TextView>(R.id.tvRank).text = "Ranking: ${movie.rank}"
                        findViewById<TextView>(R.id.tvActors).text = "Actores: ${movie.actors}"

                        // Cargar imagen con Coil
                        val posterImageView: ImageView = findViewById(R.id.ivPoster)
                        posterImageView.load(movie.posterUrl) {
                            crossfade(true)
                            placeholder(R.drawable.ic_launcher_background)
                            error(R.drawable.ic_launcher_background) // Imagen en caso de error
                        }
                        
                        // Log para depuración
                        Log.d(TAG, "Título: ${movie.title} - Año: ${movie.year}")
                    } else {
                        Log.d(TAG, "No se encontraron películas.")
                        // Opcional: limpiar los campos si no se encuentra nada
                        findViewById<TextView>(R.id.tvTitle).text = "Título: No encontrado"
                        findViewById<TextView>(R.id.tvYear).text = "Año: -"
                        findViewById<TextView>(R.id.tvRank).text = "Ranking: -"
                        findViewById<TextView>(R.id.tvActors).text = "Actores: -"
                        findViewById<ImageView>(R.id.ivPoster).setImageDrawable(null)
                    }
                } else {
                    Log.e(TAG, "Error en la llamada: ${call.errorBody()?.string()}")
                }
            }
        }
    }
}