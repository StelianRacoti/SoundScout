package core.repository

import core.model.SongDetails
import kotlinx.coroutines.flow.Flow

interface SongDetailsRepository {
    fun findSongDetailById(songId: Int): Flow<SongDetails?>
}