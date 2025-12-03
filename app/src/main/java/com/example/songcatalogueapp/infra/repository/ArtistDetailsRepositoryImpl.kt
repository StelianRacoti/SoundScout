package com.example.songcatalogueapp.infra.repository

import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.repository.ArtistDetailsRepository
import com.example.songcatalogueapp.infra.datasources.ArtistsDetailsDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ArtistDetailsRepositoryImpl @Inject constructor(
    private val artistsDetailsDataSource: ArtistsDetailsDataSource
) :
    ArtistDetailsRepository {

    override fun findArtistDetailsById(songId: Int): Flow<ArtistDetails?> = flow {
        emit(artistsDetailsDataSource.artistDetailsList.find { it.id == songId })
    }
}