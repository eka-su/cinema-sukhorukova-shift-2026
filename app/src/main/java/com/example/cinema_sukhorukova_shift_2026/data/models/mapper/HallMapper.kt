package com.example.cinema_sukhorukova_shift_2026.data.models.mapper

import com.example.cinema_sukhorukova_shift_2026.data.models.dto.HallDto
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Hall
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Place

fun HallDto.toHall(): Hall = Hall(
    name = name,
    places = places.map { row ->
        row.map { Place(type = it.type, price = it.price) }
    }
)
