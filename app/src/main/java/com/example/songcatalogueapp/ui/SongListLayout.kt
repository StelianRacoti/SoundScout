package com.example.songcatalogueapp.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
    // Collect state from ViewModel
    val state by songListViewModel.state.collectAsStateWithLifecycle()

    SongListScreen(
        uiState = state,
        onItemClick = onItemClick,
        onSearchQueryChange = songListViewModel::onSearchQueryChange,
        onToggleFavourite = songListViewModel::toggleFavouriteSongSongList
    )
}

@Composable
fun SongListScreen(
    uiState: SongListState,
    onItemClick: (Int) -> Unit,
    onToggleFavourite: (Int) -> Unit,
    onSearchQueryChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        // Page header
        PageHeader(
            title = stringResource(R.string.song_list_title),
            query = uiState.searchQuery,
            searchBarText = stringResource(R.string.song_list_search_placeholder),
            onSearchQueryChange = onSearchQueryChange
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.song_list_top_spacer_height)))

        // Loading state
        AnimatedVisibility(
            visible = uiState.isLoading,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            LoadingState()
        }

        // Song list (filtered or all songs)
        AnimatedVisibility(
            visible = !uiState.isLoading,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            SongList(
                songList = uiState.searchResults.sortedBy { it.title },
                onItemClick = onItemClick,
                onToggleFavourite = onToggleFavourite,
                favouriteSongs = uiState.favouriteSongs
            )
        }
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
        fontFamily = FontFamily(Font(R.font.bruno_ace_sc)),
        color = colorResource(R.color.md_theme_onPrimaryContainer),
        fontWeight = FontWeight.Bold,
        fontSize = dimensionResource(R.dimen.song_title_font_size).value.sp,
        maxLines = 1,
        overflow = TextOverflow.Clip,
        modifier = Modifier.basicMarquee(
            iterations = 1,
            initialDelayMillis = 1000,
            repeatDelayMillis = 2000,
            velocity = dimensionResource(R.dimen.song_title_marquee_velocity)
        )
    )

}

@Composable
private fun SongArtistElement(artist: String) {

    Text(
        text = artist,
        color = colorResource(R.color.md_theme_onPrimaryContainer),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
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
            .clip(CircleShape),
        contentDescription = null

    )
}

@Composable
private fun ListItem(
    song: Song,
    onItemClick: (Int) -> Unit,
    onFavouriteClick: (Int) -> Unit,
    isFavourite: Boolean
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorResource(R.color.md_theme_primaryContainer))
            .height(dimensionResource(R.dimen.song_list_item_height))
            .padding(horizontal = dimensionResource(R.dimen.song_list_item_horizontal_padding)),
        verticalAlignment = Alignment.CenterVertically
    ) {

        //Separate the album image and content from the heart icon, so that the heart icon can be clicked sepparately

        Row(
            modifier = Modifier
                .weight(1f)
                .clickable { onItemClick(song.id) },
            verticalAlignment = Alignment.CenterVertically
        ) {

            SongAlbumImageElement(painterResource(R.drawable.album_image))

            Spacer(Modifier.width(dimensionResource(R.dimen.song_list_item_inner_spacing)))

            // ⬅️ Text column is constrained
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                SongTitleElement(
                    song.title,
                )

                SongArtistElement(
                    song.artist,
                )

                SongGenresElement(
                    song.genres.joinToString(Constants.COMMA_SEPARATOR) { it.displayName },
                )
            }
        }


        Spacer(Modifier.width(dimensionResource(R.dimen.song_list_item_inner_spacing)))


        Icon(
            painter = painterResource(
                if (isFavourite) R.drawable.heart_full
                else R.drawable.heart_empty
            ),
            contentDescription = null,
            modifier = Modifier
                .size(dimensionResource(R.dimen.song_list_favourite_icon_size))
                .clickable { onFavouriteClick(song.id) },
            tint = colorResource(R.color.md_theme_primary)
        )
    }
}

@Composable
fun SongList(
    songList: List<Song>,
    onItemClick: (Int) -> Unit,
    onToggleFavourite: (Int) -> Unit,
    favouriteSongs: List<Int>
) {

    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(400)) + slideInHorizontally(tween(400)) { it / 5 },
        exit = ExitTransition.None
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
        ) {
            items(songList) { song ->
                ListItem(
                    song = song,
                    onItemClick = onItemClick,
                    onFavouriteClick = { onToggleFavourite(song.id) },
                    isFavourite = favouriteSongs.contains(song.id)
                )
                Spacer(Modifier.size(dimensionResource(R.dimen.list_spacer_height)))
            }
        }
    }
}

@Composable
fun PageHeader(
    title: String,
    query: String = "",
    onSearchQueryChange: ((String) -> Unit)? = null, // optional search bar
    searchBarText: String = "",
    showBackArrow: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.statusBars)
            .background(colorResource(R.color.md_theme_secondary_mediumContrast)),
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.page_header_padding)),
            verticalArrangement = Arrangement.Center
        ) {

            // Title row with optional back arrow
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (showBackArrow && onBackClick != null) {
                    Icon(
                        painter = painterResource(R.drawable.back_arrow),
                        contentDescription = null,
                        modifier = Modifier
                            .clickable { onBackClick() }
                            .size(dimensionResource(R.dimen.page_header_icon_size)),
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.page_header_icon_spacing)))
                }

                Text(
                    text = title,
                    fontSize = dimensionResource(R.dimen.page_header_title_size).value.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.bruno_ace_sc)),
                    color = colorResource(R.color.md_theme_onTertiary),
                )
            }


            // Optional search bar
            if (onSearchQueryChange != null) {
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = onSearchQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = dimensionResource(R.dimen.search_bar_min_height)), // ✅ Material-safe minimum
                    placeholder = {
                        Text(
                            text = searchBarText,
                            fontSize = dimensionResource(R.dimen.search_bar_text_size).value.sp
                        )
                    },
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = dimensionResource(R.dimen.search_bar_text_size).value.sp,
                        lineHeight = dimensionResource(R.dimen.search_bar_line_height).value.sp
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = colorResource(R.color.md_theme_onPrimaryContainer),
                        unfocusedTextColor = colorResource(R.color.md_theme_onPrimaryContainer),
                        cursorColor = colorResource(R.color.md_theme_primary),
                        focusedContainerColor = colorResource(R.color.md_theme_primaryContainer),
                        unfocusedContainerColor = colorResource(R.color.md_theme_secondaryContainer)
                    )
                )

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

    //SongList(songs, onItemClick = {})
}


@Preview
@Composable
fun headerPreview() {

    PageHeader(title = "Song Collection")
}


