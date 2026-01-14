package com.example.songcatalogueapp.ui

import com.example.songcatalogueapp.core.model.ArtistDetails

data class OnboardingState(
    val artists: List<ArtistDetails> = emptyList(),

    //  Suggested grid (genres only)
    val suggestedArtists: List<ArtistDetails> = emptyList(),

    //  Search dropdown (search only)
    val searchResults: List<ArtistDetails> = emptyList(),

    val selectedGenres: List<Int> = emptyList(),
    val searchQuery: String = ""
)
