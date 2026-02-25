package com.example.cinema_sukhorukova_shift_2026.presentation.ui.extensions

import com.example.cinema_sukhorukova_shift_2026.domain.entity.Movie

fun Movie.releaseYearForCard(): String =
    releaseDate.takeLast(4).filter { it.isDigit() }