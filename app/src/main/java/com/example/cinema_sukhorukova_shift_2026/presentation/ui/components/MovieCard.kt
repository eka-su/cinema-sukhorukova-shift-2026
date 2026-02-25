package com.example.cinema_sukhorukova_shift_2026.presentation.ui.components

import androidx.compose.foundation.background
import com.example.cinema_sukhorukova_shift_2026.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.AsyncImage
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Country
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Movie
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Person
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Ratings
import com.example.cinema_sukhorukova_shift_2026.presentation.ui.extensions.releaseYearForCard
import org.koin.compose.koinInject

@Composable
fun MovieCard(
    movie: Movie,
    showDetailsButton: Boolean,
    onDetailsClick: (() -> Unit)? = null,
    imageLoader: ImageLoader = koinInject()
) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface)
    ) {
        Column {
            MovieImageSection(
                movie = movie,
                imageLoader = imageLoader,
                textColor = colors.onSurface,
                subTextColor = colors.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            MovieInfoSection(
                movie = movie,
                showDetailsButton = showDetailsButton,
                onDetailsClick = onDetailsClick
            )
        }
    }
}
@Composable
private fun MovieImageSection(
    movie: Movie,
    imageLoader: ImageLoader,
    textColor: Color,
    subTextColor: Color
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        AsyncImage(
            model = movie.img,
            imageLoader = imageLoader,
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )

        MovieBadge(
            genre = movie.genres.firstOrNull() ?: "",
            country = movie.country.name,
            year = movie.releaseYearForCard(),
            textColor = textColor,
            subTextColor = subTextColor,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
private fun MovieBadge(
    genre: String,
    country: String,
    year: String,
    textColor: Color,
    subTextColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .height(48.dp)
            .widthIn(min = 80.dp, max = 160.dp)
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(topStart = 16.dp, bottomEnd = 16.dp)
            )
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = genre,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = textColor
        )

        Text(
            text = "$country, $year",
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = subTextColor
        )
    }
}

@Composable
private fun MovieInfoSection(
    movie: Movie,
    showDetailsButton: Boolean,
    onDetailsClick: (() -> Unit)? = null
) {
    val colors = MaterialTheme.colorScheme

    Column(modifier = Modifier.padding(horizontal = 0.dp)) {
        Text(
            text = "${movie.name} (${movie.ageRating})",
            style = MaterialTheme.typography.titleMedium,
            color = colors.onSurface
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = movie.description,
            style = MaterialTheme.typography.bodyLarge,
            color = colors.onSurface,
            maxLines = if (showDetailsButton) 3 else Int.MAX_VALUE,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(8.dp))

        RatingStarsCanvas(rating = movie.ratings.kinopoisk.toDoubleOrNull() ?: 0.0)

        if (showDetailsButton) {
            Spacer(modifier = Modifier.height(12.dp))
            PrimaryButton(
                text = stringResource(R.string.details_button),
                onClick = { onDetailsClick?.invoke() },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MovieCardPreview_Afisha() {
    val imageLoader = ImageLoader(LocalContext.current)
    MovieCard(
        movie = previewMovie,
        showDetailsButton = true,
        onDetailsClick = {},
        imageLoader = imageLoader
    )
}
private val previewMovie = Movie(
    id = "1",
    name = "Интерстеллар",
    originalName = "Interstellar",
    description = "Когда Земля становится непригодной для жизни, группа исследователей отправляется сквозь червоточину в поисках новой планеты для человечества.",
    releaseDate = "2222",
    actors = listOf(
        Person(id = "1", professions = "Actor", fullName = "Мэттью МакКонахи"),
        Person(id = "2", professions = "Actor", fullName = "Энн Хэтэуэй")
    ),
    directors = listOf(
        Person(id = "3", professions = "Director", fullName = "Кристофер Нолан")
    ),
    runtime = 169,
    ageRating = "R",
    genres = listOf("Фантастика", "Драма"),
    ratings = Ratings(kinopoisk = "8.6", imdb = "8.7"),
    img = "https://img.freepik.com/premium-photo/red-cat-isolated-white-background_333900-3173.jpg?semt=ais_hybrid&w=740&q=80",
    country = Country(id = 1, name = "США", code = "US", code2 = "USA")
)
