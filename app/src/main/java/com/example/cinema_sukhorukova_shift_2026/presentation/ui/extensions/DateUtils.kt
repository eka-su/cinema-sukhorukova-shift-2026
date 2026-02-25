package com.example.cinema_sukhorukova_shift_2026.presentation.ui.extensions

fun formatDateShort(date: String): String {
    val parts = date.split(".", "-", "/")
    if (parts.size < 2) return date

    val day = parts[0]
    val month = parts[1].toIntOrNull() ?: return date

    val monthShort = when (month) {
        1 -> "янв"; 2 -> "фев"; 3 -> "мар"; 4 -> "апр"; 5 -> "май"; 6 -> "июн"
        7 -> "июл"; 8 -> "авг"; 9 -> "сен"; 10 -> "окт"; 11 -> "ноя"; 12 -> "дек"
        else -> ""
    }

    return "$day $monthShort"
}

fun getWeekDay(index: Int): String = weekDays[index % weekDays.size]

private val weekDays = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")