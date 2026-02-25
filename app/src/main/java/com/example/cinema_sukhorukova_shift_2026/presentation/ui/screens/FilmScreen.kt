package com.example.cinema_sukhorukova_shift_2026.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cinema_sukhorukova_shift_2026.R
import com.example.cinema_sukhorukova_shift_2026.presentation.navigation.NavControllerHolder
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.ErrorView
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.LoadingView
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.MovieCard
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.ScheduleByHall
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.ScheduleDateRow
import com.example.cinema_sukhorukova_shift_2026.presentation.viewmodel.FilmViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.getKoin


@Composable
fun FilmScreen(
    filmId: String,
    viewModel: FilmViewModel = koinViewModel(),
) {
    val state by viewModel.state
    val backgroundColor = MaterialTheme.colorScheme.background
    val navController = getKoin().get<NavControllerHolder>().navController

    LaunchedEffect(filmId) {
        viewModel.loadFilm(filmId)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 16.dp)
    ) {
        when (state) {
            FilmScreenState.Initial,
            FilmScreenState.Loading -> {
                LoadingView()
            }

            is FilmScreenState.Content -> {
                FilmContent(state as FilmScreenState.Content, navController, viewModel)
            }

            is FilmScreenState.Error -> {
                ErrorView(message = (state as FilmScreenState.Error).message)
            }
        }
    }
}

@Composable
private fun FilmContent(
    content: FilmScreenState.Content,
    navController: NavController?,
    viewModel: FilmViewModel
) {
    val movie = content.movie

    Column(modifier = Modifier.fillMaxSize()) {

        // Заголовок
        FilmHeader(navController)

        LazyColumn(horizontalAlignment = Alignment.Start) {

            // Карточка фильма
            item {
                MovieCard(
                    movie = movie,
                    showDetailsButton = false
                )
            }

            // панель дат
            item {
                ScheduleDateRow(
                    schedules = content.schedule,
                    selectedDate = content.selectedDate,
                    onDateClick = viewModel::onDateSelected
                )
            }

            item { Spacer(modifier = Modifier.height(10.dp)) }

            // залы + время
            val selectedSchedule = content.schedule.firstOrNull {
                it.date == content.selectedDate
            }

            selectedSchedule?.let { schedule ->
                item {
                    ScheduleByHall(
                        schedule = schedule,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FilmHeader(navController: NavController?) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = "Назад",
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .size(24.dp)
                .clickable { navController?.popBackStack() }
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = stringResource(R.string.film_about_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
