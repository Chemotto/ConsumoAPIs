package com.chema.consumoapis

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: MovieAdapter
    
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmptyView: TextView
    private lateinit var rvMovies: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initUI()
        initObservers()
    }

    private fun initUI() {
        val etQuery = findViewById<EditText>(R.id.etQuery)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        rvMovies = findViewById(R.id.rvMovies)
        progressBar = findViewById(R.id.progressBar)
        tvEmptyView = findViewById(R.id.tvEmptyView)

        // Inicializamos el adapter con la lógica de click
        adapter = MovieAdapter(emptyList()) { movie ->
            if (movie.imdbUrl.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(movie.imdbUrl))
                startActivity(intent)
            } else {
                Toast.makeText(this, "URL no disponible", Toast.LENGTH_SHORT).show()
            }
        }
        
        rvMovies.layoutManager = LinearLayoutManager(this)
        rvMovies.adapter = adapter

        btnSearch.setOnClickListener {
            val query = etQuery.text.toString()
            if (query.isNotEmpty()) {
                viewModel.searchMovie(query)
            }
        }
    }

    private fun initObservers() {
        viewModel.movies.observe(this) { movies ->
            adapter.updateMovies(movies)
            
            if (movies.isEmpty()) {
                tvEmptyView.visibility = View.VISIBLE
                rvMovies.visibility = View.GONE
            } else {
                tvEmptyView.visibility = View.GONE
                rvMovies.visibility = View.VISIBLE
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            if (isLoading) {
                progressBar.visibility = View.VISIBLE
                rvMovies.visibility = View.GONE
                tvEmptyView.visibility = View.GONE
            } else {
                progressBar.visibility = View.GONE
                // La visibilidad de rvMovies/tvEmptyView se decide en el observer de movies
            }
        }

        viewModel.error.observe(this) { errorMessage ->
            if (errorMessage != null) {
                Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()
            }
        }
    }
}