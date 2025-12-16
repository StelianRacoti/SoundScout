package com.example.songcatalogueapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.ArtistDetails

@Composable
fun SecondScreen(onBack: () -> Unit, onFinish: () -> Unit) {

    var selectedArtists by remember { mutableStateOf(setOf<Int>()) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.md_theme_background))
    ) {
        Column {
            ScreenHeader(onBack)
            ScreenQuestion("What artists do you listen to?")

            SearchArtistBar(
                placeholderText = "Search artists",
                onSearchTextChanged = {}
            )

            val artists = listOf(
                ArtistDetails(artistName = "Dua Lipa", artistId = 1),
                ArtistDetails(artistName = "Ariana Grande", artistId = 2),
                ArtistDetails(artistName = "Daft Punk", artistId = 3),
                ArtistDetails(artistName = "Maroon Five", artistId = 4),
                ArtistDetails(artistName = "Dua Lipa", artistId = 5),
                ArtistDetails(artistName = "Ariana Grande", artistId = 6),
                ArtistDetails(artistName = "Daft Punk", artistId = 7),
                ArtistDetails(artistName = "Maroon Five", artistId = 8),
            )

            ArtistsGrid(
                artists = artists,
                onSelectionChanged = {
                    selectedArtists = it
                    //Remember to delete this !!!
                    //
                    //
                    //
                    //Log.d("Onboarding", "Selected artists IDs: $it")
                }
            )
        }
        NextScreenElement(
            displayText = "Finish",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .clickable {

                    //Remember to delete this !!!
                    //
                    //
                    //
                    //Log.d("Onboarding", "Final selection: $selectedArtists")
                    onFinish()
                }
        )
    }

}

@Composable
private fun ArtistBox(
    artist: ArtistDetails,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(150.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (!isSelected) colorResource(R.color.md_theme_primaryContainer)
                else colorResource(R.color.md_theme_primary_mediumContrast)
            )
            .clickable { onClick() }
    ) {

        Image(
            painter = painterResource(R.drawable.dualipa),
            modifier = Modifier
                .padding(bottom = 10.dp)
                .clip(CircleShape)
                .size(100.dp)
                .align(Alignment.Center),
            contentDescription = null
        )

        Text(
            text = artist.artistName,
            fontSize = 20.sp,
            color = if (isSelected)
                colorResource(R.color.md_theme_onPrimary_mediumContrast)
            else
                colorResource(R.color.md_theme_onPrimaryContainer),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 5.dp)
        )
    }
}

@Composable
private fun ArtistsGrid(
    artists: List<ArtistDetails>,
    onSelectionChanged: (Set<Int>) -> Unit
) {
    val selectedArtistIds = remember { mutableStateOf(setOf<Int>()) }

    LaunchedEffect(selectedArtistIds.value) {
        onSelectionChanged(selectedArtistIds.value)
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(artists) { artist ->
            val isSelected = selectedArtistIds.value.contains(artist.artistId)

            ArtistBox(
                artist = artist,
                isSelected = isSelected,
                onClick = {
                    selectedArtistIds.value =
                        if (isSelected)
                            selectedArtistIds.value - artist.artistId
                        else
                            selectedArtistIds.value + artist.artistId
                }
            )
        }
    }
}

