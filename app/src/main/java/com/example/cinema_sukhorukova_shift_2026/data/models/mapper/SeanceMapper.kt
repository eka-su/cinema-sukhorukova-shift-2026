package com.example.cinema_sukhorukova_shift_2026.data.models.mapper

import com.example.cinema_sukhorukova_shift_2026.data.models.dto.SeanceDto
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Seance

fun SeanceDto.toSeance(): Seance = Seance(
    time = time,
    hall = hall.toHall()
)