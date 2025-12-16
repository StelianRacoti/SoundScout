package com.example.songcatalogueapp.core.model

import java.time.LocalDate

data class ArtistDetails(
    val artistId: Int = 0,
    val id: Int = 0,                  // matches the Song id
    val artistName: String = "",
    val bio: String = "",
    val birthDate: LocalDate? = null,
    val genres: List<Genre> = emptyList<Genre>(),
    val numberOfAlbums: Int = 0 ,
    val numberOfFollowers: Int = 0
)
