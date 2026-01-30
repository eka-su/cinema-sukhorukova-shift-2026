package com.example.cinema_sukhorukova_shift_2026.data.models.mapper

import com.example.cinema_sukhorukova_shift_2026.data.models.dto.PersonDto
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Person

fun PersonDto.toPerson(): Person = Person(
    id = id,
    professions = professions.joinToString(", "),
    fullName = fullName
)