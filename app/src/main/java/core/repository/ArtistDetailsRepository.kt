package core.repository

import core.model.ArtistDetails

interface ArtistDetailsRepository {
    val artistDetailsList: List<ArtistDetails>
    fun findArtistDetailsById(songId: Int): ArtistDetails?
}