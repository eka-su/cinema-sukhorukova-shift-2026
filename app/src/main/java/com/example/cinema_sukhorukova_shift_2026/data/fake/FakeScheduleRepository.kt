package com.example.cinema_sukhorukova_shift_2026.data.fake

import com.example.cinema_sukhorukova_shift_2026.domain.entity.Hall
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Schedule
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Seance
import com.example.cinema_sukhorukova_shift_2026.domain.repository.ScheduleRepository

class FakeScheduleRepository : ScheduleRepository {

    override suspend fun getSchedule(movieId: String): List<Schedule> {
        return listOf(

            Schedule(
                date = "25-02-2026",
                seances = listOf(
                    Seance("09:30", Hall("Зал 1", emptyList())),
                    Seance("11:00", Hall("Зал 1", emptyList())),
                    Seance("12:45", Hall("Зал 1", emptyList())),
                    Seance("14:30", Hall("Зал 1", emptyList())),
                    Seance("16:15", Hall("Зал 1", emptyList())),
                    Seance("18:10", Hall("Зал 1", emptyList())),
                    Seance("20:00", Hall("Зал 1", emptyList())),

                    Seance("10:15", Hall("Зал 2", emptyList())),
                    Seance("13:20", Hall("Зал 2", emptyList())),
                    Seance("15:40", Hall("Зал 2", emptyList())),
                    Seance("18:00", Hall("Зал 2", emptyList())),
                    Seance("20:30", Hall("Зал 2", emptyList())),

                    Seance("11:45", Hall("Зал 3", emptyList())),
                    Seance("14:00", Hall("Зал 3", emptyList())),
                    Seance("16:30", Hall("Зал 3", emptyList())),
                    Seance("19:15", Hall("Зал 3", emptyList())),
                    Seance("21:00", Hall("Зал 3", emptyList())),
                    Seance("23:00", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "26-02-2026",
                seances = listOf(
                    Seance("10:00", Hall("Зал 1", emptyList())),
                    Seance("12:15", Hall("Зал 1", emptyList())),
                    Seance("14:30", Hall("Зал 2", emptyList())),
                    Seance("17:00", Hall("Зал 2", emptyList())),
                    Seance("19:20", Hall("Зал 3", emptyList())),
                    Seance("22:00", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "27-02-2026",
                seances = listOf(
                    Seance("09:50", Hall("Зал 1", emptyList())),
                    Seance("12:40", Hall("Зал 2", emptyList())),
                    Seance("16:10", Hall("Зал 2", emptyList())),
                    Seance("18:30", Hall("Зал 3", emptyList())),
                    Seance("20:45", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "28-02-2026",
                seances = listOf(
                    Seance("10:10", Hall("Зал 1", emptyList())),
                    Seance("13:00", Hall("Зал 1", emptyList())),
                    Seance("15:30", Hall("Зал 2", emptyList())),
                    Seance("18:00", Hall("Зал 3", emptyList())),
                    Seance("21:30", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "01-03-2026",
                seances = listOf(
                    Seance("09:00", Hall("Зал 1", emptyList())),
                    Seance("11:30", Hall("Зал 1", emptyList())),
                    Seance("14:00", Hall("Зал 2", emptyList())),
                    Seance("17:40", Hall("Зал 2", emptyList())),
                    Seance("20:00", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "02-03-2026",
                seances = listOf(
                    Seance("10:20", Hall("Зал 1", emptyList())),
                    Seance("13:10", Hall("Зал 2", emptyList())),
                    Seance("15:50", Hall("Зал 2", emptyList())),
                    Seance("18:20", Hall("Зал 3", emptyList())),
                    Seance("21:10", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "03-03-2026",
                seances = listOf(
                    Seance("09:40", Hall("Зал 1", emptyList())),
                    Seance("12:00", Hall("Зал 1", emptyList())),
                    Seance("14:45", Hall("Зал 2", emptyList())),
                    Seance("17:30", Hall("Зал 2", emptyList())),
                    Seance("20:20", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "04-03-2026",
                seances = listOf(
                    Seance("10:00", Hall("Зал 1", emptyList())),
                    Seance("12:50", Hall("Зал 1", emptyList())),
                    Seance("15:20", Hall("Зал 2", emptyList())),
                    Seance("18:10", Hall("Зал 3", emptyList())),
                    Seance("21:00", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "05-03-2026",
                seances = listOf(
                    Seance("09:30", Hall("Зал 1", emptyList())),
                    Seance("11:45", Hall("Зал 2", emptyList())),
                    Seance("14:10", Hall("Зал 2", emptyList())),
                    Seance("16:40", Hall("Зал 3", emptyList())),
                    Seance("19:15", Hall("Зал 3", emptyList())),
                    Seance("22:10", Hall("Зал 3", emptyList()))
                )
            ),

            Schedule(
                date = "06-03-2026",
                seances = listOf(
                    Seance("10:00", Hall("Зал 1", emptyList())),
                    Seance("13:30", Hall("Зал 2", emptyList())),
                    Seance("16:00", Hall("Зал 2", emptyList())),
                    Seance("18:40", Hall("Зал 3", emptyList())),
                    Seance("21:20", Hall("Зал 3", emptyList()))
                )
            )
        )
    }
}