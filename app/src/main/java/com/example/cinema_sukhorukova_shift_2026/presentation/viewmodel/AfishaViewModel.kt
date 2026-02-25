package com.example.cinema_sukhorukova_shift_2026.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinema_sukhorukova_shift_2026.domain.usecase.GetTodayMoviesUseCase
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.screens.AfishaScreenState
import kotlinx.coroutines.launch
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import com.example.cinema_sukhorukova_shift_2026.presentation.navigation.api.MainRouter
import kotlinx.coroutines.CoroutineExceptionHandler

class AfishaViewModel(
    private val getTodayMovies: GetTodayMoviesUseCase,
    private val router: MainRouter
) : ViewModel() {

    private val _state = mutableStateOf<AfishaScreenState>(AfishaScreenState.Initial)
    val state: State<AfishaScreenState> = _state

    private val handler = CoroutineExceptionHandler { _, ex ->
        _state.value = AfishaScreenState.Error(ex.message ?: "Неизвестная ошибка")
    }

    init {
        loadMovies()
    }

    fun loadMovies() {
        viewModelScope.launch(handler) {
            _state.value = AfishaScreenState.Loading

            val movies = runCatching { getTodayMovies() }
                .getOrElse {
                    _state.value = AfishaScreenState.Error(it.message ?: "Ошибка загрузки")
                    emptyList()
                }

            if (movies.isNotEmpty()) {
                _state.value = AfishaScreenState.Content(movies)
            }
        }
    }

    fun onMovieClick(id: String) {
        router.openFilm(id)
    }
}