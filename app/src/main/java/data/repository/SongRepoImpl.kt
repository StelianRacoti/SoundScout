package com.example.myfirstproject.project

import domain.model.Genre
import domain.repository.SongRepository

class SongRepoImplementation : SongRepository {

    override val songs: List<Song>
        get() = listOf(
            Song(
                id = 1,
                title = "Blinding Lights",
                artist = "The Weeknd",
                genres = listOf(Genre.POP, Genre.ELECTRONIC)
            ),
            Song(
                id = 2,
                title = "Bohemian Rhapsody",
                artist = "Queen",
                genres = listOf(Genre.ROCK)
            ),
            Song(
                id = 3,
                title = "Shape of You",
                artist = "Ed Sheeran",
                genres = listOf(Genre.POP)
            ),
            Song(
                id = 4,
                title = "Lose Yourself",
                artist = "Eminem",
                genres = listOf(Genre.HIP_HOP)
            ),
            Song(
                id = 5,
                title = "Uptown Funk",
                artist = "Mark Ronson",
                genres = listOf(Genre.POP)
            ),
            Song(
                id = 6,
                title = "Smells Like Teen Spirit",
                artist = "Nirvana",
                genres = listOf(Genre.ROCK, Genre.METAL)
            ),
            Song(
                id = 7,
                title = "Stay",
                artist = "The Kid LAROI",
                genres = listOf(Genre.POP)
            ),
            Song(
                id = 8,
                title = "Hotel California",
                artist = "Eagles",
                genres = listOf(Genre.ROCK, Genre.COUNTRY)
            ),
            Song(
                id = 9,
                title = "Levitating",
                artist = "Dua Lipa",
                genres = listOf(Genre.POP, Genre.RNB)
            ),
            Song(
                id = 10,
                title = "Take Five",
                artist = "The Dave Brubeck Quartet",
                genres = listOf(Genre.JAZZ)
            )
        )
}
