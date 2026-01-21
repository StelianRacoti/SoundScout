package com.example.songcatalogueapp.infra.repository

import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.model.Genre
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

    override fun getAllArtistDetails(): Flow<List<ArtistDetails>> = flow {

        emit(artistsDetailsDataSource.artistDetailsList)
    }

    override fun getArtistsByGenres(genresOrdinals: List<Int>): Flow<List<ArtistDetails>> = flow {

        val selectedGenres = genresOrdinals.mapNotNull { ordinal ->
            Genre.entries.getOrNull(ordinal)
        }

        val filteredArtists = artistsDetailsDataSource.artistDetailsList.filter { artist ->
            artist.genres.any { it in selectedGenres }
        }

        emit(filteredArtists)
    }

    override fun getArtistsByName(query: String): Flow<List<ArtistDetails>> = flow {

        if (query.isBlank()) {
            emit(artistsDetailsDataSource.artistDetailsList)
        }

        val filteredArtists = artistsDetailsDataSource.artistDetailsList.filter { artist ->
            artist.artistName.contains(query, ignoreCase = true)
        }
        emit(filteredArtists)
    }
}