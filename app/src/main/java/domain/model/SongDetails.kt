package domain.model

import java.time.LocalDate

data class SongDetails(
    val id: Int,                     // matches the Song id
    val duration: Int,               // in seconds
    val bpm: Int,
    val featuredArtists: List<String>,
    val musicVideo: Boolean,
    val noStreams: Int,
    val releaseDate: LocalDate
)

// Function to get hardcoded SongDetails
fun getSongDetails(): List<SongDetails> {
    return listOf(
        SongDetails(
            id = 1,
            duration = 200,
            bpm = 171,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 1500000000,
            releaseDate = LocalDate.of(2019, 11, 29)
        ),
        SongDetails(
            id = 2,
            duration = 355,
            bpm = 144,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 250000000,
            releaseDate = LocalDate.of(1975, 10, 31)
        ),
        SongDetails(
            id = 3,
            duration = 234,
            bpm = 96,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 330000000,
            releaseDate = LocalDate.of(2017, 1, 6)
        ),
        SongDetails(
            id = 4,
            duration = 326,
            bpm = 171,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 280000000,
            releaseDate = LocalDate.of(2002, 10, 28)
        ),
        SongDetails(
            id = 5,
            duration = 269,
            bpm = 115,
            featuredArtists = listOf("Bruno Mars"),
            musicVideo = true,
            noStreams = 370000000,
            releaseDate = LocalDate.of(2014, 11, 10)
        ),
        SongDetails(
            id = 6,
            duration = 301,
            bpm = 117,
            featuredArtists = emptyList(),
            musicVideo = true,
            noStreams = 1600000000,
            releaseDate = LocalDate.of(1991, 9, 10)
        ),
        SongDetails(
            id = 7,
            duration = 141,
            bpm = 170,
            featuredArtists = listOf("Justin Bieber"),
            musicVideo = true,
            noStreams = 2100000000,
            releaseDate = LocalDate.of(2021, 7, 9)
        ),
        SongDetails(
            id = 8,
            duration = 391,
            bpm = 75,
            featuredArtists = emptyList(),
            musicVideo = false,
            noStreams = 1000000000,
            releaseDate = LocalDate.of(1977, 2, 22)
        ),
        SongDetails(
            id = 9,
            duration = 203,
            bpm = 103,
            featuredArtists = listOf("DaBaby"),
            musicVideo = true,
            noStreams = 250000000,
            releaseDate = LocalDate.of(2020, 3, 27)
        ),
        SongDetails(
            id = 10,
            duration = 330,
            bpm = 174,
            featuredArtists = emptyList(),
            musicVideo = false,
            noStreams = 500000000,
            releaseDate = LocalDate.of(1959, 9, 21)
        )
    )
}
