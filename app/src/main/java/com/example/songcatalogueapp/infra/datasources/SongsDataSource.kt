package com.example.songcatalogueapp.infra.datasources

import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.model.Genre
import javax.inject.Inject

class SongsDataSource @Inject constructor() {
    val songs: List<Song> = listOf(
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
        ),
        Song(
            id = 11,
            title = "Save Your Tears",
            artist = "The Weeknd",
            genres = listOf(Genre.POP, Genre.ELECTRONIC)
        ),
        Song(
            id = 12,
            title = "Another One Bites the Dust",
            artist = "Queen",
            genres = listOf(Genre.ROCK, Genre.FUNK)
        ),
        Song(
            id = 13,
            title = "Perfect",
            artist = "Ed Sheeran",
            genres = listOf(Genre.POP)
        ),
        Song(
            id = 14,
            title = "Rap God",
            artist = "Eminem",
            genres = listOf(Genre.HIP_HOP)
        ),
        Song(
            id = 15,
            title = "Valerie",
            artist = "Mark Ronson",
            genres = listOf(Genre.POP, Genre.FUNK)
        ),
        Song(
            id = 16,
            title = "Come As You Are",
            artist = "Nirvana",
            genres = listOf(Genre.ROCK, Genre.GRUNGE)
        ),
        Song(
            id = 17,
            title = "Without You",
            artist = "The Kid LAROI",
            genres = listOf(Genre.POP, Genre.HIP_HOP)
        ),
        Song(
            id = 18,
            title = "Desperado",
            artist = "Eagles",
            genres = listOf(Genre.ROCK, Genre.COUNTRY)
        ),
        Song(
            id = 19,
            title = "Don't Start Now",
            artist = "Dua Lipa",
            genres = listOf(Genre.POP, Genre.DANCE)
        ),
        Song(
            id = 20,
            title = "Blue Rondo à la Turk",
            artist = "The Dave Brubeck Quartet",
            genres = listOf(Genre.JAZZ)
        )
    )
}