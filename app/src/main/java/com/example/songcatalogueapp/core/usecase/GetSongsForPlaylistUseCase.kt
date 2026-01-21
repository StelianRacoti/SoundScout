package com.example.songcatalogueapp.core.usecase

import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.repository.PlaylistRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class GetSongsForPlaylistUseCase @Inject constructor(
    private val playlistRepository: PlaylistRepository
) {

    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(playlistId: Int): Flow<List<Song>> {
        return playlistRepository.getPlaylistById(playlistId).flatMapLatest { playlist ->
            playlist?.let { playlistRepository.mapSongDetailsToSong(it.songs) }
                ?: flowOf(emptyList())
        }
    }
}