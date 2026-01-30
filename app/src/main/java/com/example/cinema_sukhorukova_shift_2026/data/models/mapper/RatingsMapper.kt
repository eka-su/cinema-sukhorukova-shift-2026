package com.example.cinema_sukhorukova_shift_2026.data.models.mapper

import com.example.cinema_sukhorukova_shift_2026.data.models.dto.RatingsDto
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Ratings

fun RatingsDto.toRatings(): Ratings = Ratings(
    kinopoisk = kinopoisk,
    imdb = imdb
)