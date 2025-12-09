package com.example.songcatalogueapp.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.Genre
import com.example.songcatalogueapp.ui.viewmodel.SongListViewModel
import com.example.songcatalogueapp.util.Constants


@Composable
fun SongListScreen(
    songListViewModel: SongListViewModel,
    onItemClick: (Int) -> Unit
) {

    val state by songListViewModel.state.collectAsStateWithLifecycle()
    SongListScreen(state, onItemClick)

}

@Composable
fun SongListScreen(
    uiState: SongListState,
    onItemClick: (Int) -> Unit
) {

    AnimatedVisibility(visible = uiState.isLoading, enter = fadeIn(), exit = fadeOut()) {
        LoadingState()
    }
    AnimatedVisibility(visible = !uiState.isLoading, enter = fadeIn(), exit = fadeOut()) {
        SongList(
            uiState.songList, onItemClick
        )
    }
}

@Composable
fun LoadingState() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun SongTitleElement(songTitle: String) {

    Text(
        text = songTitle,
        color = colorResource(R.color.md_theme_onPrimaryContainer),
        fontWeight = FontWeight.Bold,
        fontSize = dimensionResource(R.dimen.song_title_font_size).value.sp
    )

}

@Composable
private fun SongArtistElement(artist: String) {

    Text(
        text = artist,
        color = colorResource(R.color.md_theme_onPrimaryContainer),
        fontSize = dimensionResource(R.dimen.song_artist_font_size).value.sp
    )
}

@Composable
private fun SongGenresElement(genres: String) {

    Text(
        text = genres,
        color = colorResource(R.color.md_theme_onPrimaryContainer),
        fontSize = dimensionResource(R.dimen.song_genre_font_size).value.sp
    )
}

@Composable
private fun SongAlbumImageElement(contentPainter: Painter) {

    Image(
        painter = contentPainter,
        modifier = Modifier
            .size(size = dimensionResource(R.dimen.song_image_size))
            .padding(dimensionResource(R.dimen.song_image_padding))
            .clip(CircleShape),
        contentDescription = null

    )
}

@Composable
private fun ListItem(song: Song, onItemClick: (Int) -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(song.id) }
            .background(colorResource(R.color.md_theme_primaryContainer))
            .height(dimensionResource(R.dimen.item_height)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SongAlbumImageElement(painterResource(R.drawable.album_image))

        Spacer(Modifier.size(dimensionResource(R.dimen.item_spacer_height)))
        Column(verticalArrangement = Arrangement.Center) {
            SongTitleElement(song.title)
            SongArtistElement(song.artist)
            SongGenresElement(song.genres.joinToString(Constants.COMMA_SEPARATOR) { it.name })
        }
    }
}

@Composable
fun SongList(songList: List<Song>, onItemClick: (Int) -> Unit) {

    var visible by remember { mutableStateOf(false) }

    // Trigger entry animation once when the screen appears
    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(400)) + slideInHorizontally(tween(400)) { it / 5 },
        exit = ExitTransition.None
    ) {
        LazyColumn {
            items(songList) { song ->
                ListItem(song = song, onItemClick = onItemClick)
                Spacer(Modifier.size(dimensionResource(R.dimen.list_spacer_height)))
            }
        }
    }
}

@Preview
@Composable
fun songListScreenPreview() {

    // Hard code a small list of songs
    val songs: List<Song> = listOf(
        Song(
            id = 1,
            title = "Blinding Lights",
            artist = "The Weeknd",
            genres = listOf(Genre.POP, Genre.ELECTRONIC)
        ),
        Song(
            id = 2,
            title = "Bohemian Rhapsody",
            artist = "Queen",
            genres = listOf(Genre.ROCK)
        ),
        Song(
            id = 3,
            title = "Shape of You",
            artist = "Ed Sheeran",
            genres = listOf(Genre.POP)
        ),
        Song(
            id = 4,
            title = "Lose Yourself",
            artist = "Eminem",
            genres = listOf(Genre.HIP_HOP)
        ),
        Song(
            id = 5,
            title = "Uptown Funk",
            artist = "Mark Ronson",
            genres = listOf(Genre.POP)
        )
    )

    SongList(songs, onItemClick = {})
}



