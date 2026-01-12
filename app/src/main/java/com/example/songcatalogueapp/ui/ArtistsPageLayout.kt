package com.example.songcatalogueapp.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.ui.viewmodel.ArtistsPageViewModel
import com.example.songcatalogueapp.util.Constants
import com.example.songcatalogueapp.util.formatFollowers
import kotlinx.coroutines.selects.select

@Composable
fun ArtistsPageScreen(
    artistsPageViewModel: ArtistsPageViewModel,
    onItemClick: (Int) -> Unit
) {
    val state by artistsPageViewModel.state.collectAsStateWithLifecycle()

    ArtistsPageScreen(
        uiState = state,
        onItemClick = artistsPageViewModel::toggleArtistSelection,
        onSearchQueryChange = artistsPageViewModel::onArtistsSearchQueryChange
    )
}

@Composable
fun ArtistsPageScreen(
    uiState: ArtistsPageState,
    onItemClick: (Int) -> Unit,
    onSearchQueryChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        // Page header
        PageHeader(
            title = "Artists",
            query = uiState.searchQuery,
            searchBarText = "Search artists...",
            onSearchQueryChange = onSearchQueryChange
        )

        // Artist list (filtered or all artists)
        AnimatedVisibility(
            visible = !uiState.isLoading,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            ArtistList(
                artists = uiState.searchResult,
                selectedArtistIds = uiState.selectedArtists,
                onItemClick = onItemClick
            )
        }
    }

}

@Composable
fun ArtistList(
    artists: List<ArtistDetails>,
    selectedArtistIds: List<Int>,
    onItemClick: (Int) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(artists) { artist ->
            ArtistListItem(artist, selectedArtistIds = selectedArtistIds, onItemClick = onItemClick)
        }
    }
}

@Composable
fun ArtistListItem(
    artist: ArtistDetails,
    selectedArtistIds: List<Int>,
    onItemClick: (Int) -> Unit
) {
    val isSelected = artist.id in selectedArtistIds

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(artist.id) }
            .background(
                if (isSelected) colorResource(R.color.md_theme_primary)
                else colorResource(R.color.md_theme_primaryContainer)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Artist photo placeholder
        Image(
            painter = painterResource(R.drawable.dualipa),
            contentDescription = null,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Artist info
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = artist.artistName,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily(Font(R.font.bruno_ace_sc)),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = if (isSelected) colorResource(R.color.md_theme_onPrimary)
                else colorResource(R.color.md_theme_onPrimaryContainer)
            )

            Text(
                text = artist.genres.joinToString(", ") { it.displayName },
                fontSize = 20.sp,
                color = if (isSelected) colorResource(R.color.md_theme_onPrimary)
                else colorResource(R.color.md_theme_onPrimaryContainer)
            )

            Text(
                text = "${formatFollowers(artist.numberOfFollowers)} followers",
                fontSize = 20.sp,
                color = if (isSelected) colorResource(R.color.md_theme_onPrimary)
                else colorResource(R.color.md_theme_onPrimaryContainer)
            )
        }

        // Selection icon
        Icon(
            painter = painterResource(
                if (isSelected) R.drawable.check else R.drawable.plus
            ),
            tint = if (isSelected)
                colorResource(R.color.md_theme_onPrimary)
            else
                colorResource(R.color.md_theme_onSecondaryContainer),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }

    // Separator
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(colorResource(R.color.md_theme_outline))
    )
}



@Preview
@Composable
fun ArtistPagePreview() {
    PageHeader(title = "Artists")
}