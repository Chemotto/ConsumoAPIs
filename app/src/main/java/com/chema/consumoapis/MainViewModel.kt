package com.chema.consumoapis

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _movies = MutableLiveData<List<MovieResponse>>()
    val movies: LiveData<List<MovieResponse>> get() = _movies

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> get() = _error

    private val repository = MovieRepository()

    fun searchMovie(query: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _isLoading.postValue(true)
            _error.postValue(null) // Reset error before new search

            val result = repository.searchMovies(query)

            result.onSuccess { moviesList ->
                _movies.postValue(moviesList)
            }

            result.onFailure { exception ->
                _error.postValue(exception.message ?: "Error desconocido")
                _movies.postValue(emptyList())
            }

            _isLoading.postValue(false)
        }
    }
}