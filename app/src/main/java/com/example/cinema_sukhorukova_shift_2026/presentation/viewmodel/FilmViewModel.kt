package com.example.cinema_sukhorukova_shift_2026.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.example.cinema_sukhorukova_shift_2026.domain.usecase.GetMovieByIdUseCase
import com.example.cinema_sukhorukova_shift_2026.domain.usecase.GetMovieScheduleUseCase
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.screens.FilmScreenState

class FilmViewModel(
    private val getFilmById: GetMovieByIdUseCase,
    private val getMovieSchedule: GetMovieScheduleUseCase
) : ViewModel() {

    private val _state = mutableStateOf<FilmScreenState>(FilmScreenState.Initial)
    val state: State<FilmScreenState> = _state

    fun loadFilm(filmId: String) {
        viewModelScope.launch {
            _state.value = FilmScreenState.Loading
            fetchFilmData(filmId)
        }
    }

    private suspend fun fetchFilmData(filmId: String) {
        runCatching {
            val movie = getFilmById(filmId)
            val schedule = getMovieSchedule(filmId)
            val defaultDate = schedule.firstOrNull()?.date
            FilmScreenState.Content(
                movie = movie,
                schedule = schedule,
                selectedDate = defaultDate
            )
        }.onSuccess { updateState(it) }
            .onFailure { updateState(FilmScreenState.Error("Ошибка загрузки")) }
    }

    private fun updateState(newState: FilmScreenState) {
        _state.value = newState
    }

    fun onDateSelected(date: String) {
        val current = _state.value as? FilmScreenState.Content ?: return
        _state.value = current.copy(selectedDate = date)
    }
}