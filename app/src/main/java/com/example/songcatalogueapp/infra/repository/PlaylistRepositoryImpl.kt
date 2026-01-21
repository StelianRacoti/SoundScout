package com.example.songcatalogueapp.infra.repository

import androidx.compose.ui.graphics.Color
import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.core.model.Playlist
import com.example.songcatalogueapp.core.model.PlaylistColor
import com.example.songcatalogueapp.core.model.PlaylistIDs
import com.example.songcatalogueapp.core.model.PlaylistTitle
import com.example.songcatalogueapp.core.model.SongDetails
import com.example.songcatalogueapp.core.repository.PlaylistRepository
import com.example.songcatalogueapp.core.repository.SongDetailsRepository
import com.example.songcatalogueapp.core.repository.SongRepository
import com.example.songcatalogueapp.core.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PlaylistRepositoryImpl @Inject constructor(
    private val songDetailsRepository: SongDetailsRepository,
    private val userRepository: UserRepository,
    private val songRepository: SongRepository
) : PlaylistRepository {
    override fun getGeneratedPlaylists(): Flow<List<Playlist>> =
        combine(
            songDetailsRepository.songs,
            userRepository.getSelectedArtists(),
            userRepository.getSelectedGenres(),
            userRepository.getFavouriteSongs()
        ) { songs, selectedArtists, selectedGenres, favouriteSongIds ->

            val favouriteArtistsSongs = songs.filter {
                it.artistID in selectedArtists
            }

            val favouriteGenresSongs = songs.filter {
                it.genres.any { genre -> genre.ordinal in selectedGenres }
            }

            val discoverSongs = songs.filter {
                it.artistID !in selectedArtists &&
                        it.genres.any { genre -> genre.ordinal in selectedGenres }
            }

            val favouriteSongs = songs.filter {
                favouriteSongIds?.contains(it.id) == true
            }

            listOfNotNull(
                buildPlaylist(
                    id = PlaylistIDs.FAV_ARTISTS,
                    titleKey = PlaylistTitle.YOUR_FAV_ARTISTS,
                    songs = favouriteArtistsSongs
                ), buildPlaylist(
                    id = PlaylistIDs.FAV_GENRES,
                    titleKey = PlaylistTitle.YOUR_FAV_GENRES,
                    songs = favouriteGenresSongs
                ), buildPlaylist(
                    id = PlaylistIDs.DISCOVER,
                    titleKey = PlaylistTitle.DISCOVER,
                    songs = discoverSongs
                ), buildPlaylist(
                    id = PlaylistIDs.YOUR_SHELF,
                    titleKey = PlaylistTitle.YOUR_SHELF,
                    songs = favouriteSongs
                )

            )
        }

    override fun getPlaylistById(id: Int): Flow<Playlist?> =
        getGeneratedPlaylists().map { playlists ->
            playlists.find { it.id == id }
        }

    private fun buildPlaylist(
        id: Int,
        titleKey: PlaylistTitle,
        songs: List<SongDetails>
    ): Playlist? {
        return if (songs.isNotEmpty()) {
            val color = when (id) {
                PlaylistIDs.YOUR_SHELF -> PlaylistColor.Pastels[0]
                PlaylistIDs.FAV_ARTISTS -> PlaylistColor.Pastels[1]
                PlaylistIDs.FAV_GENRES -> PlaylistColor.Pastels[2]
                PlaylistIDs.DISCOVER -> PlaylistColor.Pastels[3]
                else -> Color.White
            }
            Playlist(
                id = id,
                titleKey = titleKey,
                songs = songs,
                color = color
            )
        } else null
    }


    // the following method is used in order to be able to reuse the SongList composable
    // it turns a flow of a list of SongDetails into a flow of list of the corresponding Song
    override fun mapSongDetailsToSong(songDetails: List<SongDetails>): Flow<List<Song>> =
        combine(
            songDetails.map { songDetails ->
                songRepository.findSongById(songDetails.id)
            }
        ) { songsArray ->
            songsArray.toList()
        }
}