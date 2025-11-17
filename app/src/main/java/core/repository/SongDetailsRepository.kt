package core.repository

import core.model.SongDetails

interface SongDetailsRepository {
    val songDetailsList: List<SongDetails>

    fun findSongDetailById(songId: Int): SongDetails?
}