package com.example.songcatalogueapp.ui

import android.util.Log
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.ui.viewmodel.OnboardingViewModel


@Composable
fun SecondScreen(
    onboardingViewModel: OnboardingViewModel,
    onBack: () -> Unit,
    onNext: () -> Unit
) {

    var selectedArtistIds by remember { mutableStateOf(setOf<Int>()) }
    val state by onboardingViewModel.state.collectAsStateWithLifecycle()

    // Load artists once
    LaunchedEffect(Unit) {
        onboardingViewModel.getAllArtists()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.md_theme_background))
    ) {
        Image(
            painter = painterResource(R.drawable.background_onboarding),
            contentDescription = null,
            modifier = Modifier.matchParentSize()
        )

        Column {
            ScreenHeader(title = stringResource(R.string.onboarding_artists_title), onBack)

            // 🔍 Search bar — delegated to ViewModel
            SearchArtistBarWithSuggestions(
                query = state.searchQuery,
                onQueryChange = onboardingViewModel::onSearchQueryChange,
                artists = state.searchResults,
                selectedArtistIds = selectedArtistIds,
                onArtistToggled = { artist ->
                    selectedArtistIds =
                        if (selectedArtistIds.contains(artist.artistId))
                            selectedArtistIds - artist.artistId
                        else
                            selectedArtistIds + artist.artistId
                }
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.onboarding_section_spacing)))

            SectionHeader(title = stringResource(R.string.onboarding_artists_section_suggested))

            Log.d("Onboarding debug", "Selected genres are ${state.selectedGenres}")

            // 🎨 Grid uses filteredArtists (single source of truth)
            ArtistsGrid(
                artists = state.suggestedArtists,
                selectedArtistIds = selectedArtistIds,
                onArtistToggled = { artist ->
                    selectedArtistIds =
                        if (selectedArtistIds.contains(artist.artistId))
                            selectedArtistIds - artist.artistId
                        else
                            selectedArtistIds + artist.artistId
                }
            )
        }

        // ✅ Finish button
        NextScreenElement(
            displayText = stringResource(R.string.onboarding_finish_button),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(dimensionResource(R.dimen.first_screen_next_button_padding))
                .clickable {
                    onboardingViewModel.saveUserPreferences(
                        genres = state.selectedGenres,
                        artists = selectedArtistIds.toList()
                    )
                    onNext()
                }
        )
    }
}

@Composable
fun SectionHeader(title: String, modifier: Modifier = Modifier) {

    Text(
        text = title,
        fontSize = dimensionResource(R.dimen.onboarding_section_header_text_size).value.sp,
        fontWeight = FontWeight.Bold,
        color = colorResource(R.color.md_theme_primary_mediumContrast),
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = dimensionResource(R.dimen.onboarding_screen_padding_horizontal),
                vertical = dimensionResource(R.dimen.onboarding_section_header_padding_vertical)
            )
    )
}


@Composable
fun SearchArtistBarWithSuggestions(
    query: String,
    onQueryChange: (String) -> Unit,
    artists: List<ArtistDetails>,
    selectedArtistIds: Set<Int>,
    onArtistToggled: (ArtistDetails) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(modifier = modifier.fillMaxWidth()) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { onQueryChange(it) },
                placeholder = {
                    Text(
                        text = stringResource(R.string.onboarding_artists_search_placeholder),
                        fontSize = dimensionResource(R.dimen.onboarding_search_text_size).value.sp
                    )
                },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = colorResource(R.color.md_theme_onPrimaryContainer),
                    unfocusedTextColor = colorResource(R.color.md_theme_onPrimaryContainer),
                    disabledTextColor = colorResource(R.color.md_theme_onPrimaryContainer),
                    cursorColor = colorResource(R.color.md_theme_primary),
                    focusedContainerColor = colorResource(R.color.md_theme_primaryContainer),
                    unfocusedContainerColor = colorResource(R.color.md_theme_secondaryContainer),
                    disabledContainerColor = colorResource(R.color.md_theme_secondaryContainer),
                    focusedBorderColor = colorResource(R.color.md_theme_primary),
                    unfocusedBorderColor = colorResource(R.color.md_theme_outline),
                    disabledBorderColor = colorResource(R.color.md_theme_outline),
                    focusedPlaceholderColor = colorResource(R.color.md_theme_onSecondaryContainer),
                    unfocusedPlaceholderColor = colorResource(R.color.md_theme_onSecondaryContainer),
                    disabledPlaceholderColor = colorResource(R.color.md_theme_onSecondaryContainer)
                ),
                textStyle = LocalTextStyle.current.copy(fontSize = dimensionResource(R.dimen.onboarding_search_text_size).value.sp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimensionResource(R.dimen.onboarding_search_horizontal_padding))
            )

            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        painter = painterResource(R.drawable.clear),
                        contentDescription = "Clear"
                    )
                }
            }
        }
    }

    // Suggestions list with dropdown animation
    AnimatedVisibility(
        visible = query.isNotEmpty() && artists.isNotEmpty(),
        enter = expandVertically(
            expandFrom = Alignment.Top,
            animationSpec = tween(durationMillis = 250)
        ) + fadeIn(animationSpec = tween(200)),
        exit = shrinkVertically(
            shrinkTowards = Alignment.Top,
            animationSpec = tween(durationMillis = 200)
        ) + fadeOut(animationSpec = tween(150))
    ) {
        ArtistSuggestionsList(
            artists = artists,
            selectedArtistIds = selectedArtistIds,
            onArtistToggled = onArtistToggled,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = dimensionResource(R.dimen.onboarding_search_horizontal_padding))
        )
    }
}


@Composable
fun ArtistSuggestionsList(
    artists: List<ArtistDetails>,
    selectedArtistIds: Set<Int>,
    onArtistToggled: (ArtistDetails) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyColumn(
        modifier = modifier
            .heightIn(max = dimensionResource(R.dimen.onboarding_suggestions_max_height))
            .padding(vertical = dimensionResource(R.dimen.onboarding_suggestions_vertical_padding)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.onboarding_suggestions_item_spacing))
    ) {
        items(artists) { artist ->
            SuggestionArtistBox(
                artist = artist,
                isSelected = selectedArtistIds.contains(artist.artistId),
                onClick = { onArtistToggled(it) }
            )
        }
    }
}


@Composable
fun ArtistBox(
    artist: ArtistDetails,
    isSelected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .size(dimensionResource(R.dimen.onboarding_artist_box_size))
            .clip(RoundedCornerShape(dimensionResource(R.dimen.onboarding_artist_box_corner_radius)))
            .background(
                if (!isSelected) colorResource(R.color.md_theme_primaryContainer)
                else colorResource(R.color.md_theme_primary_mediumContrast)
            )
            .border(
                width = dimensionResource(R.dimen.onboarding_artist_box_border_width),
                color = colorResource(R.color.md_theme_primary), // choose a subtle outline color
                shape = RoundedCornerShape(dimensionResource(R.dimen.onboarding_artist_box_corner_radius))
            )
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(R.drawable.dualipa),
            modifier = Modifier
                .padding(top = dimensionResource(R.dimen.onboarding_artist_image_top_padding))
                .clip(CircleShape)
                .size(dimensionResource(R.dimen.onboarding_artist_image_size))
                .align(Alignment.TopCenter),
            contentDescription = null
        )
        Text(
            text = artist.artistName,
            fontSize = dimensionResource(R.dimen.onboarding_artist_name_text_size).value.sp,
            color = if (isSelected) colorResource(R.color.md_theme_onPrimary_mediumContrast)
            else colorResource(R.color.md_theme_onPrimaryContainer),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(
                    bottom = dimensionResource(R.dimen.onboarding_artist_name_bottom_padding),
                )
        )
        // Check/Plus icon in bottom-right corner
        Icon(
            painter = painterResource(if (isSelected) R.drawable.check else R.drawable.plus),
            contentDescription = if (isSelected) "Selected" else "Add",
            tint = if (isSelected)
                colorResource(R.color.md_theme_onPrimary_mediumContrast)
            else
                colorResource(R.color.md_theme_onPrimaryContainer),
            modifier = Modifier
                .size(dimensionResource(R.dimen.onboarding_artist_action_icon_size))
                .align(Alignment.TopEnd)
                .padding(dimensionResource(R.dimen.onboarding_artist_action_icon_padding))
        )

    }
}

@Composable
fun SuggestionArtistBox(
    artist: ArtistDetails,
    isSelected: Boolean,
    onClick: (ArtistDetails) -> Unit
) {

    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(dimensionResource(R.dimen.onboarding_artist_box_corner_radius)))
            .background(
                if (isSelected) colorResource(R.color.md_theme_primary_mediumContrast)
                else colorResource(R.color.md_theme_primaryContainer)
            )
            .border(
                width = dimensionResource(R.dimen.onboarding_artist_box_border_width),
                color = colorResource(R.color.md_theme_primary), // choose a subtle outline color
                shape = RoundedCornerShape(dimensionResource(R.dimen.onboarding_artist_box_corner_radius))
            )
            .clickable {
                onClick(artist)
                if (!isSelected) {
                    Toast.makeText(
                        context,
                        "${artist.artistName} added to favourites",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        context,
                        "${artist.artistName} removed from favourites",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .padding(
                horizontal = dimensionResource(R.dimen.onboarding_suggestion_padding_horizontal),
                vertical = dimensionResource(R.dimen.onboarding_suggestion_padding_vertical)
            )
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.dualipa), // replace with actual artist image
                contentDescription = null,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.onboarding_suggestion_image_size))
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.onboarding_artist_name_end_padding)))
            Text(
                text = artist.artistName,
                fontSize = dimensionResource(R.dimen.onboarding_artist_name_text_size).value.sp,
                color = if (isSelected)
                    colorResource(R.color.md_theme_onPrimary)
                else colorResource(R.color.md_theme_onPrimaryContainer),
                fontWeight = if (isSelected) FontWeight.Bold
                else FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )
            Icon(
                painter = painterResource(if (isSelected) R.drawable.check else R.drawable.plus),
                contentDescription = if (isSelected) "Selected" else "Add",
                tint = if (isSelected)
                    colorResource(R.color.md_theme_onPrimary_mediumContrast)
                else
                    colorResource(R.color.md_theme_onPrimaryContainer),
                modifier = Modifier.size(dimensionResource(R.dimen.onboarding_suggestion_icon_size))
            )
        }
    }
}


@Composable
fun ArtistsGrid(
    artists: List<ArtistDetails>,
    selectedArtistIds: Set<Int>,
    onArtistToggled: (ArtistDetails) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(
            start = dimensionResource(R.dimen.onboarding_artist_grid_spacing),
            end = dimensionResource(R.dimen.onboarding_artist_grid_spacing),
            top = dimensionResource(R.dimen.onboarding_artist_grid_spacing),
            bottom = dimensionResource(R.dimen.onboarding_artist_grid_bottom_padding)
        ),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.onboarding_artist_grid_spacing)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.onboarding_artist_grid_spacing)),
        modifier = modifier
    ) {
        items(artists) { artist ->
            ArtistBox(
                artist = artist,
                isSelected = selectedArtistIds.contains(artist.artistId),
                onClick = { onArtistToggled(artist) }
            )
        }
    }
}


@Preview
@Composable
fun ArtistBoxPreview() {

    ArtistBox(
        ArtistDetails(artistName = "The IDK Loartet"),
        isSelected = false,
        onClick = {})
}

