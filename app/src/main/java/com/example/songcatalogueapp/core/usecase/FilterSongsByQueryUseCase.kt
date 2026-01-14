package com.example.songcatalogueapp.core.usecase

import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.repository.SongRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FilterSongsByQueryUseCase @Inject constructor(
    private val repository: SongRepository
) {

    operator fun invoke(query: String): Flow<List<Song>> {
        return repository.searchSongs(query)
    }
}