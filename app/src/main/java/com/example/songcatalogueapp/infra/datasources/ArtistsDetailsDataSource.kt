package com.example.songcatalogueapp.infra.datasources

import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.model.Genre
import java.time.LocalDate
import javax.inject.Inject

class ArtistsDetailsDataSource @Inject constructor() {
    val artistDetailsList: List<ArtistDetails> = listOf(
        ArtistDetails(
            artistId = 1,
            id = 1,
            artistName = "The Weeknd",
            bio = "Abel Tesfaye, known professionally as The Weeknd, is a Canadian singer, songwriter, and record producer.",
            birthDate = LocalDate.of(1990, 2, 16),
            genres = listOf(Genre.POP, Genre.ELECTRONIC, Genre.RNB),
            numberOfAlbums = 5,
            numberOfFollowers = 30000000,
        ),
        ArtistDetails(
            artistId = 2,
            id = 2,
            artistName = "Queen",
            bio = "Queen is a British rock band formed in London in 1970, known for their iconic hits.",
            birthDate = null,
            genres = listOf(Genre.ROCK),
            numberOfAlbums = 15,
            numberOfFollowers = 25000000
        ),
        ArtistDetails(
            artistId = 3,
            id = 3,
            artistName = "Ed Sheeran",
            bio = "Edward Christopher Sheeran is an English singer-songwriter known for his pop hits worldwide.",
            birthDate = LocalDate.of(1991, 2, 17),
            genres = listOf(Genre.POP),
            numberOfAlbums = 6,
            numberOfFollowers = 35000000
        ),
        ArtistDetails(
            artistId = 4,
            id = 4,
            artistName = "Eminem",
            bio = "Marshall Bruce Mathers III, known as Eminem, is an American rapper, songwriter, and record producer.",
            birthDate = LocalDate.of(1972, 10, 17),
            genres = listOf(Genre.HIP_HOP),
            numberOfAlbums = 11,
            numberOfFollowers = 40000000
        ),
        ArtistDetails(
            artistId = 5,
            id = 5,
            artistName = "Mark Ronson",
            bio = "Mark Daniel Ronson is an English-American musician, DJ, songwriter and record producer.",
            birthDate = LocalDate.of(1975, 9, 4),
            genres = listOf(Genre.POP, Genre.FUNK),
            numberOfAlbums = 6,
            numberOfFollowers = 12000000
        ),
        ArtistDetails(
            artistId = 6,
            id = 6,
            artistName = "Nirvana",
            bio = "Nirvana was an American rock band formed in Aberdeen, Washington, in 1987.",
            birthDate = null,
            genres = listOf(Genre.ROCK, Genre.METAL, Genre.GRUNGE),
            numberOfAlbums = 3,
            numberOfFollowers = 22000000
        ),
        ArtistDetails(
            artistId = 7,
            id = 7,
            artistName = "The Kid LAROI",
            bio = "Charlton Kenneth Jeffrey Howard, known professionally as The Kid LAROI, is an Australian rapper and singer.",
            birthDate = LocalDate.of(2003, 8, 17),
            genres = listOf(Genre.POP, Genre.HIP_HOP),
            numberOfAlbums = 1,
            numberOfFollowers = 15000000
        ),
        ArtistDetails(
            artistId = 8,
            id = 8,
            artistName = "Eagles",
            bio = "The Eagles are an American rock band formed in Los Angeles in 1971.",
            birthDate = null,
            genres = listOf(Genre.ROCK, Genre.COUNTRY),
            numberOfAlbums = 7,
            numberOfFollowers = 18000000
        ),
        ArtistDetails(
            artistId = 9,
            id = 9,
            artistName = "Dua Lipa",
            bio = "Dua Lipa is an English singer and songwriter known for her disco-influenced pop music.",
            birthDate = LocalDate.of(1995, 8, 22),
            genres = listOf(Genre.POP, Genre.RNB),
            numberOfAlbums = 3,
            numberOfFollowers = 28000000
        ),
        ArtistDetails(
            artistId = 10,
            id = 10,
            artistName = "The Dave Brubeck Quartet",
            bio = "The Dave Brubeck Quartet was a jazz combo, formed in 1951, known for their innovative time signatures.",
            birthDate = null,
            genres = listOf(Genre.JAZZ),
            numberOfAlbums = 20,
            numberOfFollowers = 5000000
        )
    )
}