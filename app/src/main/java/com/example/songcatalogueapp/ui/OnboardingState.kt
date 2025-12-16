package com.example.songcatalogueapp.ui

import com.example.songcatalogueapp.core.model.Genre

data class OnboardingState(
    val pickedGenres: List<Genre> = emptyList(),
    val pickedArtists: List<Int> = emptyList()
)
