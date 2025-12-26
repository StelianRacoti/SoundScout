package com.example.songcatalogueapp.infra.datasources

import com.example.songcatalogueapp.core.model.SongDetails
import java.time.LocalDate
import javax.inject.Inject

class SongsDetailsDataSource @Inject constructor() {
    val songsDetailsList: List<SongDetails> = listOf(
        SongDetails(
            id = 1,
            duration = 200,
            bpm = 171,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 1500000000,
            releaseDate = LocalDate.of(2019, 11, 29),
            videoID = "fHI8X4OXluQ",
            lyrics = "I've been tryna call\nI've been on my own for long enough\nMaybe you can show me how to love"
        ),
        SongDetails(
            id = 2,
            duration = 355,
            bpm = 144,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 250000000,
            releaseDate = LocalDate.of(1975, 10, 31),
            videoID = "fJ9rUzIMcZQ",
            lyrics = "Is this the real life?\nIs this just fantasy?\nCaught in a landslide"
        ),
        SongDetails(
            id = 3,
            duration = 234,
            bpm = 96,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 330000000,
            releaseDate = LocalDate.of(2017, 1, 6),
            videoID = "JGwWNGJdvx8",
            lyrics = "The club isn't the best place to find a lover\nSo the bar is where I go\nMe and my friends at the table doing shots"
        ),
        SongDetails(
            id = 4,
            duration = 326,
            bpm = 171,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 280000000,
            releaseDate = LocalDate.of(2002, 10, 28),
            videoID = "xFYQQPAOz7Y",
            lyrics = "Look at the stars\nLook how they shine for you\nAnd everything you do"
        ),
        SongDetails(
            id = 5,
            duration = 269,
            bpm = 115,
            featuredArtists = listOf("Bruno Mars"),
            musicVideo = true,
            noStreams = 370000000,
            releaseDate = LocalDate.of(2014, 11, 10),
            videoID = "OPf0YbXqDm0",
            lyrics = "This hit, that ice cold\nMichelle Pfeiffer, that white gold\nThis one for them hood girls"
        ),
        SongDetails(
            id = 6,
            duration = 301,
            bpm = 117,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 1600000000,
            releaseDate = LocalDate.of(1991, 9, 10),
            videoID = "hTWKbfoikeg",
            lyrics = "Load up on guns, bring your friends\nIt's fun to lose and to pretend\nShe's overboard and self-assured"
        ),
        SongDetails(
            id = 7,
            duration = 141,
            bpm = 170,
            featuredArtists = listOf("Justin Bieber"),
            musicVideo = true,
            noStreams = 2100000000,
            releaseDate = LocalDate.of(2021, 7, 9),
            videoID = "kTJczUoc26U",
            lyrics = "I’m at a place in my life\nI’m so happy that you’re alive\nI can’t believe what you did"
        ),
        SongDetails(
            id = 8,
            duration = 391,
            bpm = 75,
            featuredArtists = emptyList(),
            musicVideo = false,
            noStreams = 1000000000,
            releaseDate = LocalDate.of(1977, 2, 22),
            videoID = "dLl4PZtxia8",
            lyrics = "Just a small-town girl\nLiving in a lonely world\nShe took the midnight train going anywhere"
        ),
        SongDetails(
            id = 9,
            duration = 203,
            bpm = 103,
            featuredArtists = listOf("DaBaby"),
            musicVideo = true,
            noStreams = 250000000,
            releaseDate = LocalDate.of(2020, 3, 27),
            videoID = "TUVcZfQe",
            lyrics = "I’m out of my mind\nI don’t even know\nI might go insane"
        ),
        SongDetails(
            id = 10,
            duration = 330,
            bpm = 174,
            featuredArtists = emptyList(),
            musicVideo = false,
            noStreams = 500000000,
            releaseDate = LocalDate.of(1959, 9, 21),
            videoID = "DHuW1h1wHw",
            lyrics = "Oh, when you were here before\nCouldn't look you in the eye\nYou're just like an angel"
        )
    )
}
