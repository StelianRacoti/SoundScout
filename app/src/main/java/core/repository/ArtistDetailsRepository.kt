package core.repository

import core.model.ArtistDetails
import kotlinx.coroutines.flow.Flow

interface ArtistDetailsRepository {
    fun findArtistDetailsById(songId: Int): Flow<ArtistDetails?>
}