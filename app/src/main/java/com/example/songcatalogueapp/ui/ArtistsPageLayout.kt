package com.example.songcatalogueapp.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.ui.viewmodel.ArtistsPageViewModel
import com.example.songcatalogueapp.util.formatFollowers

@Composable
fun ArtistsPageScreen(
    artistsPageViewModel: ArtistsPageViewModel
) {

    val state by artistsPageViewModel.state.collectAsStateWithLifecycle()

    ArtistsPageScreen(
        uiState = state,
        onArtistClick = { artistsPageViewModel.onArtistClicked(it) },
        onSearchQueryChange = artistsPageViewModel::onArtistsSearchQueryChange,
        selectedArtists = state.selectedArtists,
        lastToggledArtistId = state.lastToggledArtistId,
        onToggleDeferred = { artistsPageViewModel.toggleArtistSelectionDeferred(it) }
    )
}

@Composable
fun ArtistsPageScreen(
    uiState: ArtistsPageState,
    onArtistClick: (Int) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    selectedArtists: List<Int>,
    lastToggledArtistId: Int?,
    onToggleDeferred: (Int) -> Unit
) {

    Column(modifier = Modifier.fillMaxSize()) {

        PageHeader(
            title = "Artists",
            query = uiState.searchQuery,
            searchBarText = "Search artists...",
            onSearchQueryChange = onSearchQueryChange
        )

        // Animated list visibility
        AnimatedVisibility(
            visible = !uiState.isLoading,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            ArtistList(
                artists = uiState.searchResult,
                selectedArtistIds = selectedArtists,
                lastToggledArtistId = lastToggledArtistId,
                onArtistClick = onArtistClick,
                onToggleDeferred = onToggleDeferred
            )
        }
    }
}

@Composable
fun ArtistList(
    artists: List<ArtistDetails>,
    selectedArtistIds: List<Int>,
    lastToggledArtistId: Int?,
    onArtistClick: (Int) -> Unit,
    onToggleDeferred: (Int) -> Unit
) {

    val favouriteArtists = artists.filter { it.id in selectedArtistIds }.sortedBy { it.artistName }
    val otherArtists = artists.filter { it.id !in selectedArtistIds }.sortedBy { it.artistName }

    LazyColumn(modifier = Modifier.fillMaxSize()) {

        if (favouriteArtists.isNotEmpty()) {
            item { ArtistSectionHeader(title = stringResource(R.string.favourite_artists_section_title)) }
            items(favouriteArtists, key = { "fav -${it.id}" }) { artist ->
                AnimatedArtistListItem(
                    artist = artist,
                    isSelected = true,
                    animate = artist.id == lastToggledArtistId,
                    onArtistClick = onArtistClick,
                    onToggleDeferred = onToggleDeferred
                )
            }
        }

        if (otherArtists.isNotEmpty()) {
            item { ArtistSectionHeader(title = stringResource(R.string.other_artists_section_title)) }
            items(otherArtists, key = { "other -${it.id} " }) { artist ->
                AnimatedArtistListItem(
                    artist = artist,
                    isSelected = false,
                    animate = artist.id == lastToggledArtistId,
                    onArtistClick = onArtistClick,
                    onToggleDeferred = onToggleDeferred
                )
            }
        }
    }
}

@Composable
fun ArtistListItem(
    artist: ArtistDetails,
    selectedArtistIds: List<Int>,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isSelected = artist.id in selectedArtistIds

    Column(modifier = modifier) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onItemClick(artist.id) }
                .background(
                    if (isSelected) colorResource(R.color.md_theme_primary)
                    else colorResource(R.color.md_theme_primaryContainer)
                )
                .heightIn(min = dimensionResource(R.dimen.artist_item_heightIn))
                .padding(horizontal = dimensionResource(R.dimen.artist_item_padding_horizontal)),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(R.drawable.dualipa),
                contentDescription = null,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.artist_item_image_size))
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.artist_item_image_content_spacer_width)))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = artist.artistName,
                    fontSize = dimensionResource(R.dimen.artist_item_name_fontSize).value.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.bruno_ace_sc)),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = if (isSelected)
                        colorResource(R.color.md_theme_onPrimary)
                    else
                        colorResource(R.color.md_theme_onPrimaryContainer)
                )

                Text(
                    text = artist.genres.joinToString(", ") { it.displayName },
                    fontSize = dimensionResource(R.dimen.artist_item_genres_fontSize).value.sp,
                    color = if (isSelected)
                        colorResource(R.color.md_theme_onPrimary)
                    else
                        colorResource(R.color.md_theme_onPrimaryContainer)
                )

                Text(
                    text = "${formatFollowers(artist.numberOfFollowers)} followers",
                    fontSize = dimensionResource(R.dimen.artist_item_followers_fontSize).value.sp,
                    color = if (isSelected)
                        colorResource(R.color.md_theme_onPrimary)
                    else
                        colorResource(R.color.md_theme_onPrimaryContainer)
                )
            }

            Icon(
                painter = painterResource(
                    if (isSelected) R.drawable.check else R.drawable.plus
                ),
                tint = if (isSelected)
                    colorResource(R.color.md_theme_onPrimary)
                else
                    colorResource(R.color.md_theme_onPrimaryContainer),
                contentDescription = null,
                modifier = Modifier.size(dimensionResource(R.dimen.artist_item_icon_size))
            )
        }

        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(
                    dimensionResource(R.dimen.list_spacer_height)
                )
                .background(colorResource(R.color.md_theme_background))
        )
    }
}

@Composable
fun AnimatedArtistListItem(
    artist: ArtistDetails,
    isSelected: Boolean,
    animate: Boolean,
    onArtistClick: (Int) -> Unit,
    onToggleDeferred: (Int) -> Unit
) {
    var visible by remember { mutableStateOf(true) }

    // Animate only when this is the toggled artist
    LaunchedEffect(animate) {
        if (animate) {
            visible = false                 // slide out
            kotlinx.coroutines.delay(200)    // wait for exit animation
            onToggleDeferred(artist.id)     // toggle in ViewModel
            visible = true                  // slide in in new section
        }
    }

    AnimatedVisibility(
        visible = visible,
        enter = slideInHorizontally { -it } + fadeIn(),
        exit = slideOutHorizontally { -it } + fadeOut()
    ) {
        ArtistListItem(
            artist = artist,
            selectedArtistIds = if (isSelected) listOf(artist.id) else emptyList(),
            onItemClick = { onArtistClick(artist.id) },
            modifier = Modifier.animateContentSize()
        )
    }
}

@Composable
fun ArtistSectionHeader(title: String) {
    Text(
        text = title,
        modifier = Modifier
            .fillMaxWidth()
            .background(colorResource(R.color.md_theme_background))
            .padding(
                horizontal = dimensionResource(R.dimen.artist_section_horizontal_padding),
                vertical = dimensionResource(R.dimen.artist_section_vertical_padding)
            ),
        fontSize = dimensionResource(R.dimen.artist_section_fontSize).value.sp,
        fontWeight = FontWeight.Bold,
        color = colorResource(R.color.md_theme_primary)
    )
}


@Preview
@Composable
fun ArtistPagePreview() {
    PageHeader(title = "Artists")
}