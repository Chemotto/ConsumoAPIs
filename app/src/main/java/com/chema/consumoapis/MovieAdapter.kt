package com.chema.consumoapis

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load

class MovieAdapter(
    private var movies: List<MovieResponse>,
    private val onMovieClick: (MovieResponse) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    class MovieViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val ivPoster: ImageView = view.findViewById(R.id.ivPoster)
        private val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        private val tvYear: TextView = view.findViewById(R.id.tvYear)
        private val tvActors: TextView = view.findViewById(R.id.tvActors)
        private val tvGenre: TextView = view.findViewById(R.id.tvGenre)
        private val tvRating: TextView = view.findViewById(R.id.tvRating)

        fun bind(movie: MovieResponse, onMovieClick: (MovieResponse) -> Unit) {
            tvTitle.text = movie.title
            tvYear.text = movie.year.toString()
            tvActors.text = "Actores: ${movie.actors}"
            tvGenre.text = "Género: Desconocido"
            tvRating.text = "Edad: Desconocida"
            
            ivPoster.load(movie.posterUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_launcher_background)
                error(R.drawable.ic_launcher_background)
            }
            itemView.setOnClickListener { onMovieClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movies[position], onMovieClick)
    }

    override fun getItemCount(): Int = movies.size

    fun updateMovies(newMovies: List<MovieResponse>) {
        movies = newMovies
        notifyDataSetChanged()
    }
}