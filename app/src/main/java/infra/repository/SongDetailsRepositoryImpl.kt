package infra.repository

import core.model.SongDetails
import core.repository.SongDetailsRepository
import infra.datasources.SongsDetailsDataSource

class SongDetailsRepositoryImpl(
    private val songDetailsDataSource: SongsDetailsDataSource
) : SongDetailsRepository {

    override val songDetailsList: List<SongDetails>
        get() = songDetailsDataSource.songsDetailsList

    override fun findSongDetailById(songId: Int): SongDetails? {
        return songDetailsList.find { it.id == songId }
    }
}