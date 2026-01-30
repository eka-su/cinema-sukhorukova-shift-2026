package com.example.cinema_sukhorukova_shift_2026.data.models.mapper

import com.example.cinema_sukhorukova_shift_2026.data.models.dto.ScheduleDto
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Schedule

fun ScheduleDto.toSchedule(): Schedule = Schedule(
    date = date,
    seances = seances.map { it.toSeance() }
)
