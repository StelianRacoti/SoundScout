package com.example.songcatalogueapp.core.repository

import com.example.songcatalogueapp.core.model.ArtistDetails
import kotlinx.coroutines.flow.Flow

interface ArtistDetailsRepository {
    fun findArtistDetailsById(songId: Int): Flow<ArtistDetails?>

    fun getAllArtistDetails() : Flow<List<ArtistDetails>>

    fun getArtistsByGenres(genresOrdinals: List<Int>): Flow<List<ArtistDetails>>

    fun getArtistsByName(query: String): Flow<List<ArtistDetails>>
}