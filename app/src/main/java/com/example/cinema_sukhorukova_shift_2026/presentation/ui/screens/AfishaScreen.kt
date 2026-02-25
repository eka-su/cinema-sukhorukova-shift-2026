package com.example.cinema_sukhorukova_shift_2026.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import coil.ImageLoader
import com.example.cinema_sukhorukova_shift_2026.R
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Movie
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.ErrorView
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.LoadingView
import org.koin.androidx.compose.koinViewModel
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.components.MovieCard
import com.example.cinema_sukhorukova_shift_2026.presentation.viewmodel.AfishaViewModel

@Composable
fun AfishaScreen(
    viewModel: AfishaViewModel = koinViewModel(),
) {
    val state by viewModel.state
    val backgroundColor = MaterialTheme.colorScheme.background

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 16.dp)
    ) {
        Column {
            AfishaHeader()

            when (state) {
                AfishaScreenState.Initial,
                AfishaScreenState.Loading -> {
                    LoadingView(modifier = Modifier.weight(1f))
                }

                is AfishaScreenState.Content -> {
                    val movies = (state as AfishaScreenState.Content).movies
                    MoviesList(movies = movies, onMovieClick = viewModel::onMovieClick)
                }

                is AfishaScreenState.Error -> {
                    ErrorView(
                        message = stringResource(R.string.loading_error),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun AfishaHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_left),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(40.dp))

        Text(
            text = stringResource(R.string.afisha_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}


@Composable
private fun MoviesList(
    movies: List<Movie>,
    onMovieClick: (String) -> Unit
) {
    LazyColumn(
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(movies) { movie ->
            MovieCard(
                movie = movie,
                showDetailsButton = true,
                onDetailsClick = { onMovieClick(movie.id) },
                imageLoader = ImageLoader(LocalContext.current)
            )
        }
    }
}
