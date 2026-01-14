package com.example.songcatalogueapp.core.usecase

import com.example.songcatalogueapp.core.model.Playlist
import com.example.songcatalogueapp.core.repository.PlaylistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPlaylistsUseCase @Inject constructor(
    private val playlistRepository: PlaylistRepository
) {
    operator fun invoke() : Flow<List<Playlist>> {
        return playlistRepository.getGeneratedPlaylists()
    }

}