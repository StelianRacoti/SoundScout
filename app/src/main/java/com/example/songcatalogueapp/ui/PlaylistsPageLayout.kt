package com.example.songcatalogueapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.Playlist
import com.example.songcatalogueapp.core.model.PlaylistColor
import com.example.songcatalogueapp.ui.viewmodel.PlaylistsViewModel
import com.example.songcatalogueapp.ui.viewmodel.SongListViewModel


@Composable
fun PlaylistsPageScreen(
    playlistsViewModel: PlaylistsViewModel,
    onSongClick: (Int) -> Unit
) {
    val state by playlistsViewModel.state.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        // Dynamic header: show "Playlists" or selected playlist's title
        PageHeader(
            title = state.selectedPLaylist?.title ?: "Playlists",
            showBackArrow = if(state.selectedPLaylist != null) true else false,
            onBackClick = { playlistsViewModel.clearSelectedPlaylist() }
        )

        if (state.selectedPLaylist==null) {
            // Show playlist grid
            PlaylistGrid(
                playlistsList = state.playlistsList,
                onClick = { playlist ->
                    playlistsViewModel.selectPlaylist(playlist)
                }
            )
        } else {
            // Show songs in selected playlist
            SongList(
                songList = state.selectedPlaylistSongs,
                onItemClick = onSongClick,
                onToggleFavourite = playlistsViewModel::toggleFavouriteSongPlaylist,
                favouriteSongs = state.favouriteSongs
            )
        }
    }
}

@Composable
fun PlaylistGrid(
    playlistsList: List<Playlist>,
    onClick: (Playlist) -> Unit
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        itemsIndexed(playlistsList) {index,  playlist ->
            PlaylistCard(playlist = playlist, onClick = onClick, index = index)

        }
    }
}

@Composable
fun PlaylistCard(
    playlist: Playlist,
    index: Int,
    modifier: Modifier = Modifier,
    onClick: (Playlist) -> Unit
) {

    val background = PlaylistColor.getBackground(index)
    val textColor = PlaylistColor.getTextColor(index)

    Column(
        modifier = modifier
            .clickable { onClick(playlist) }
    ) {

        Box(
            modifier = Modifier
                .aspectRatio(1f) // perfect square
                .clip(RoundedCornerShape(16.dp))
                .background(color = background)
                .padding(12.dp)
        ) {
            // Song count badge (bottom-left)
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .clip(RoundedCornerShape(12.dp))
                    .background(textColor)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${playlist.songs.size} songs",
                    fontSize = 13.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
            }

            // Heart icon centered
            Icon(
                painter = painterResource(R.drawable.heart_full),
                contentDescription = "Playlist favorite",
                modifier = Modifier.align(Alignment.Center).size(100.dp),
                tint = textColor
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = playlist.title,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            color = colorResource(R.color.md_theme_onPrimaryContainer),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Preview
@Composable
fun PlaylistPreview() {
    val playlist = Playlist(id = 2, title = "Demo playlist")
    val playlists = listOf<Playlist>(
        Playlist(title = "Play 1"),
        Playlist(title = "Play 2"),
        Playlist(title = "Play 3"),
        Playlist(title = "Play 4"),
        Playlist(title = "Play 5"),
        Playlist(title = "Play 2"),
        Playlist(title = "Play 3"),
        Playlist(title = "Play 4"),
        Playlist(title = "Play 5")
    )
    Column(modifier = Modifier.fillMaxSize()) {

        PageHeader(
            title = "Playlists"
        )
        PlaylistGrid(playlistsList = playlists, onClick = {})
    }
}