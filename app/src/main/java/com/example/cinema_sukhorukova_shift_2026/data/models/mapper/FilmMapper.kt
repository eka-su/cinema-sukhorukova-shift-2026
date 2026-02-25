package com.example.cinema_sukhorukova_shift_2026.data.models.mapper

import com.example.cinema_sukhorukova_shift_2026.data.models.dto.FilmDto
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Movie

fun FilmDto.toMovie(): Movie = Movie(
    id = id,
    name = name,
    originalName = originalName,
    description = description,
    releaseDate = releaseDate,
    actors = actors.map { it.toPerson() },
    directors = directors.map { it.toPerson() },
    runtime = runtime,
    ageRating = ageRating,
    genres = genres,
    ratings = userRatings.toRatings(),
    img = if (img.startsWith("/")) "https://shift-intensive.ru/api$img" else img,
    country = country.toCountry()
)
