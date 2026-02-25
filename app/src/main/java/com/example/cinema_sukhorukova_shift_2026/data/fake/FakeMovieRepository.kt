package com.example.cinema_sukhorukova_shift_2026.data.fake

import com.example.cinema_sukhorukova_shift_2026.domain.entity.Country
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Movie
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Person
import com.example.cinema_sukhorukova_shift_2026.domain.entity.Ratings
import com.example.cinema_sukhorukova_shift_2026.domain.repository.MovieRepository
import kotlinx.coroutines.delay

class FakeMovieRepository : MovieRepository {

    private val movies = listOf(

        Movie(
            id = "1",
            name = "Интерстеллар",
            originalName = "Interstellar",
            description = "Команда исследователей отправляется через червоточину в космосе, чтобы обеспечить выживание человечества.",
            releaseDate = "2014",
            actors = listOf(
                Person("1", "Актер", "Мэттью МакКонахи"),
                Person("2", "Актер", "Энн Хэтэуэй")
            ),
            directors = listOf(
                Person("3", "Режиссер", "Кристофер Нолан")
            ),
            runtime = 169,
            ageRating = "12+",
            genres = listOf("Фантастика", "Драма"),
            ratings = Ratings("8.6", "8.7"),
            img = "https://irecommend.ru/sites/default/files/imagecache/copyright1/user-images/2832007/4BkMacDPepKaracama4g.jpg",
            country = Country(1, "США", "US", "USA")
        ),

        Movie(
            id = "2",
            name = "Начало",
            originalName = "Inception",
            description = "Профессиональный вор внедряется в сны людей, чтобы украсть их идеи.",
            releaseDate = "2010",
            actors = listOf(
                Person("4", "Актер", "Леонардо ДиКаприо")
            ),
            directors = listOf(
                Person("3", "Режиссер", "Кристофер Нолан")
            ),
            runtime = 148,
            ageRating = "12+",
            genres = listOf("Фантастика", "Боевик"),
            ratings = Ratings("8.7", "8.8"),
            img = "https://images.iptv.rt.ru/images/c6u8pirir4sslltu7f3g.jpg",
            country = Country(1, "США", "US", "USA")
        ),

        Movie(
            id = "3",
            name = "Дюна",
            originalName = "Dune",
            description = "История Пола Атрейдеса, молодого наследника могущественного дома.",
            releaseDate = "2021",
            actors = listOf(
                Person("5", "Актер", "Тимоти Шаламе")
            ),
            directors = listOf(
                Person("6", "Режиссер", "Дени Вильнёв")
            ),
            runtime = 155,
            ageRating = "12+",
            genres = listOf("Фантастика", "Приключения"),
            ratings = Ratings("8.1", "8.0"),
            img = "https://avatars.mds.yandex.net/get-mpic/6256254/2a0000019206af83dcc435be6d24c6aae97c/orig",
            country = Country(2, "Канада", "CA", "CAN")
        ),

        Movie(
            id = "4",
            name = "Бойцовский клуб",
            originalName = "Fight Club",
            description = "Офисный работник создает подпольный бойцовский клуб.",
            releaseDate = "1999",
            actors = listOf(
                Person("7", "Актер", "Брэд Питт"),
                Person("8", "Актер", "Эдвард Нортон")
            ),
            directors = listOf(
                Person("9", "Режиссер", "Дэвид Финчер")
            ),
            runtime = 139,
            ageRating = "18+",
            genres = listOf("Драма"),
            ratings = Ratings("8.8", "8.8"),
            img = "https://avatars.mds.yandex.net/i?id=b85a820fe12f1e356597d8c03bce2ec2e19313c1-4769309-images-thumbs&n=13",
            country = Country(1, "США", "US", "USA")
        ),

        Movie(
            id = "5",
            name = "Матрица",
            originalName = "The Matrix",
            description = "Хакер узнает, что реальность — это симуляция.",
            releaseDate = "1999",
            actors = listOf(
                Person("10", "Актер", "Киану Ривз")
            ),
            directors = listOf(
                Person("11", "Режиссер", "Лана Вачовски")
            ),
            runtime = 136,
            ageRating = "16+",
            genres = listOf("Фантастика", "Боевик"),
            ratings = Ratings("8.5", "8.7"),
            img = "https://avatars.mds.yandex.net/i?id=860baa18fef006e30d7f4abe028c7a66_l-5449619-images-thumbs&n=13",
            country = Country(1, "США", "US", "USA")
        ),

        Movie(
            id = "6",
            name = "Гладиатор",
            originalName = "Gladiator",
            description = "Римский генерал становится гладиатором и мстит за предательство.",
            releaseDate = "2000",
            actors = listOf(
                Person("12", "Актер", "Рассел Кроу")
            ),
            directors = listOf(
                Person("13", "Режиссер", "Ридли Скотт")
            ),
            runtime = 155,
            ageRating = "16+",
            genres = listOf("Исторический", "Драма"),
            ratings = Ratings("8.6", "8.5"),
            img = "https://www.film.ru/sites/default/files/images/03(147).jpg",
            country = Country(3, "Великобритания", "GB", "GBR")
        )
    )

    override suspend fun getTodayMovies(): List<Movie> {
        delay(700)
        return movies
    }

    override suspend fun getMovie(id: String): Movie {
        return movies.first { it.id == id }
    }
}