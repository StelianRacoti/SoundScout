package com.example.songcatalogueapp.ui

import android.net.Uri
import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.model.Genre

data class ProfilePageState(
    val favouriteArtists: List<ArtistDetails> = emptyList(),
    val favouriteGenres: List<Genre> = listOf(Genre.POP),
    val nickname: String = "Demo Nickname",
    val name: String = "Demo Name",
    val profileImageUri: Uri? = null
)
