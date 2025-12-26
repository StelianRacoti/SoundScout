package com.example.songcatalogueapp.ui

import com.example.songcatalogueapp.core.model.ArtistDetails

data class OnboardingState(
    val selectedGenres: List<Int> = emptyList(),
    val artists: List<ArtistDetails> = emptyList(),
    val filteredArtists: List<ArtistDetails> = emptyList()
)
