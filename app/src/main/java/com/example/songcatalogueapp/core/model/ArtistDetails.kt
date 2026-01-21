package com.example.songcatalogueapp.core.model

import java.time.LocalDate

data class ArtistDetails(
    val artistId: Int = 0,
    val id: Int = 0,
    val artistName: String = "",
    val bio: String = "",
    val birthDate: LocalDate? = null,
    val genres: List<Genre> = emptyList(),
    val numberOfAlbums: Int = 0,
    val numberOfFollowers: Int = 0
)
