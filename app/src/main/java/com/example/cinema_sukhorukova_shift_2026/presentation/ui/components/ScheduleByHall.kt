package com.example.cinema_sukhorukova_shift_2026.presentation.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Hall
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Schedule
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Seance
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.theme.Inter
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.theme.StarEmpty

@Composable
fun ScheduleByHall(
    schedule: Schedule,
    modifier: Modifier = Modifier
) {
    val grouped = schedule.seances.groupBy { it.hall.name }

    Column(modifier = modifier) {
        grouped.forEach { (hallName, seances) ->
            HallSchedule(hallName = hallName, seances = seances)
        }
    }
}

@Composable
private fun HallSchedule(
    hallName: String,
    seances: List<Seance>
) {
    Text(
        text = hallName,
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 12.sp
    )

    Spacer(Modifier.height(8.dp))

    val chunkedSeances = seances.chunked(4)
    chunkedSeances.forEach { rowSeances ->
        SeancesRow(seances = rowSeances)
    }

    Spacer(Modifier.height(16.dp))
}

@Composable
private fun SeancesRow(seances: List<Seance>) {
    Row {
        seances.forEach { seance ->
            TimeChip(
                time = seance.time,
                onClick = { /*TODO: обработка клика*/ },
                modifier = Modifier.padding(end = 16.dp, bottom = 16.dp),
                borderColor = StarEmpty
            )
        }
    }
}

@Composable
fun TimeChip(
    time: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    borderColor: Color
) {
    Box(
        modifier = modifier
            .size(width = 67.dp, height = 40.dp)
            .border(1.dp, borderColor, RoundedCornerShape(8.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = time,
            color = MaterialTheme.colorScheme.onBackground,
            fontFamily = Inter,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ScheduleByHallPreview() {
    val schedule = Schedule(
        date = "2026-01-31",
        seances = listOf(
            Seance(
                time = "11:40",
                hall = Hall(
                    name = "Зал 1",
                    places = emptyList()
                )
            ),
            Seance(
                time = "12:30",
                hall = Hall(
                    name = "Зал 1",
                    places = emptyList()
                )
            ),
            Seance(
                time = "13:15",
                hall = Hall(
                    name = "Зал 1",
                    places = emptyList()
                )
            ),
            Seance(
                time = "14:00",
                hall = Hall(
                    name = "Зал 2",
                    places = emptyList()
                )
            ),
            Seance(
                time = "15:20",
                hall = Hall(
                    name = "Зал 2",
                    places = emptyList()
                )
            ),
            Seance(
                time = "15:20",
                hall = Hall(
                    name = "Зал 2",
                    places = emptyList()
                )
            ),
            Seance(
                time = "15:20",
                hall = Hall(
                    name = "Зал 2",
                    places = emptyList()
                )
            ),
            Seance(
                time = "15:20",
                hall = Hall(
                    name = "Зал 2",
                    places = emptyList()
                )
            )

        )
    )

    ScheduleByHall(schedule = schedule)
}
