package com.example.songcatalogueapp.ui

import com.example.songcatalogueapp.core.model.ArtistDetails

data class ArtistsPageState(
    val artistsList: List<ArtistDetails> = emptyList(),
    val selectedArtists: List<Int> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val searchResult: List<ArtistDetails> = emptyList(),
    val lastToggledArtistId: Int? = null,
)