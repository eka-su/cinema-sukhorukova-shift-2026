package com.example.cinema_sukhorukova_shift_2026.data.models.mapper

import com.example.cinema_sukhorukova_shift_2026.data.models.dto.CountryDto
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Country
fun CountryDto.toCountry(): Country = Country(
    id = id,
    name = name,
    code = code,
    code2 = code2
)