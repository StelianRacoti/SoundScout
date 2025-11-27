package com.example.songcatalogueapp.core.repository

import com.example.songcatalogueapp.core.model.ArtistDetails
import kotlinx.coroutines.flow.Flow

interface ArtistDetailsRepository {
    fun findArtistDetailsById(songId: Int): Flow<ArtistDetails?>
}