package com.example.cinema_sukhorukova_shift_2026.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Schedule
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.extensions.formatDateShort
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.extensions.getWeekDay
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.theme.CinemaTheme

@Composable
fun ScheduleDateItem(
    date: String,
    weekDay: String,
    isSelected: Boolean,
    onClick: (String) -> Unit
) {
    val cardBackground = MaterialTheme.colorScheme.secondaryContainer
    val selectedBackground = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onSurface

    Box(
        modifier = Modifier
            .height(40.dp)
            .width(96.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) selectedBackground else cardBackground)
            .clickable { onClick(date) },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$weekDay, ${formatDateShort(date)}",
            style = MaterialTheme.typography.bodyMedium,
            color = textColor
        )
    }
}

@Composable
fun ScheduleDateRow(
    schedules: List<Schedule>,
    selectedDate: String?,
    onDateClick: (String) -> Unit
) {
    val containerColor = MaterialTheme.colorScheme.secondaryContainer

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(containerColor)
        ) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                itemsIndexed(schedules, key = { _, item -> item.date }) { index, schedule ->
                    ScheduleDateItem(
                        date = schedule.date,
                        weekDay = getWeekDay(index),
                        isSelected = schedule.date == selectedDate,
                        onClick = onDateClick
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScheduleDateRowPreview() {
    val schedules = listOf(
        Schedule(date = "2026-01-31", seances = emptyList()),
        Schedule(date = "2026-02-01", seances = emptyList()),
        Schedule(date = "2026-02-02", seances = emptyList()),
        Schedule(date = "2026-02-03", seances = emptyList()),
        Schedule(date = "2026-02-04", seances = emptyList())
    )

    CinemaTheme {
        ScheduleDateRow(
            schedules = schedules,
            selectedDate = "2026-02-01",
            onDateClick = {}
        )
    }
}