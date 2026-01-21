package com.example.songcatalogueapp.ui

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.Genre
import com.example.songcatalogueapp.ui.viewmodel.OnboardingViewModel
import kotlinx.coroutines.delay


@Composable
private fun GenreSelection(
    genres: List<Genre>,
    selectedGenres: Set<Int>,
    onSelectionChanged: (Set<Int>) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = dimensionResource(R.dimen.genre_selection_column_horizontal_padding))
            .padding(top = dimensionResource(R.dimen.genre_selection_column_top_padding)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.genre_selection_vertical_arrangement_spacing)),
        contentPadding = PaddingValues(
            bottom = dimensionResource(R.dimen.genre_selection_content_padding_bottom),
            top = dimensionResource(R.dimen.genre_selection_content_padding_top)
        )
    ) {
        itemsIndexed(
            items = genres,
            key = { _, genre -> genre.ordinal }
        ) { index, genre ->
            GenreCard(
                genre = genre,
                selected = selectedGenres.contains(genre.ordinal),
                onClick = {
                    val updatedSelection =
                        if (selectedGenres.contains(genre.ordinal))
                            selectedGenres - genre.ordinal
                        else
                            selectedGenres + genre.ordinal

                    onSelectionChanged(updatedSelection)
                },
                index = index
            )
        }
    }
}


@Composable
fun FirstScreen(
    onboardingViewModel: OnboardingViewModel,
    onNext: () -> Unit,
    onBack: () -> Unit
) {

    var selectedGenres by remember { mutableStateOf(setOf<Int>()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.background_onboarding),
            contentDescription = null,
            modifier = Modifier.matchParentSize()
        )
        Column(
            modifier = Modifier.padding(bottom = dimensionResource(R.dimen.first_screen_bottom_padding))
        ) {
            ScreenHeader(title = stringResource(R.string.first_screen_title), onBack)

            GenreSelection(
                genres = Genre.entries,
                selectedGenres = selectedGenres,
                onSelectionChanged = { newSelection ->
                    selectedGenres = newSelection
                    Log.d("Onboarding", "Selected genres: ${newSelection.map { it }}")
                }
            )
        }

        NextScreenElement(
            displayText = stringResource(R.string.first_screen_next_button_text),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(dimensionResource(R.dimen.first_screen_next_button_padding))
                .alpha(if (selectedGenres.isNotEmpty()) 1f else 0.4f)
                .clickable(enabled = selectedGenres.isNotEmpty()) {
                    Log.d(
                        "Onboarding",
                        "Final selected genres: ${selectedGenres.map { it }}"
                    )
                    onboardingViewModel.setSelectedGenres(selectedGenres.toList())
                    onNext()
                }
        )
    }
}

@Composable
private fun GenreCard(
    genre: Genre,
    selected: Boolean,
    onClick: () -> Unit,
    index: Int
) {

    var isPressed by remember { mutableStateOf(false) }

    // Scale animation (same behavior as before)
    val scale by animateFloatAsState(
        targetValue = if (isPressed || selected) 1.1f else 1f,
        animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing),
        label = "scale"
    )

    var hasAnimated by rememberSaveable(genre.ordinal) {
        mutableStateOf(false)
    }

    val visible = hasAnimated

    val offsetY by animateDpAsState(
        targetValue = if (visible) 0.dp else (-50).dp,
        animationSpec = tween(400, easing = FastOutSlowInEasing),
        label = "offset"
    )

    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(400, easing = FastOutSlowInEasing),
        label = "alpha"
    )

    LaunchedEffect(genre.ordinal) {
        if (!hasAnimated) {
            delay(index * 50L)
            hasAnimated = true
        }
    }

    AnimatedVisibility(visible = visible) {
        ElevatedCard(
            modifier = Modifier
                .padding(horizontal = dimensionResource(R.dimen.first_screen_elevatedcard_horizontal_padding))
                .fillMaxWidth()
                .offset(y = offsetY)
                .height(dimensionResource(R.dimen.first_screen_elevatedcard_height))
                .alpha(alpha)
                .scale(scale)
                .clickable {
                    isPressed = true
                    onClick()
                    isPressed = false
                },
            elevation = CardDefaults.elevatedCardElevation(
                defaultElevation = dimensionResource(R.dimen.first_screen_elevatedcard_selected_elevation)
            ),
            colors = CardDefaults.elevatedCardColors(
                containerColor = if (selected)
                    colorResource(R.color.md_theme_primary)
                else
                    colorResource(R.color.md_theme_secondaryContainer)
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = dimensionResource(R.dimen.first_screen_genre_box_hor_padding),
                        vertical = dimensionResource(R.dimen.first_screen_genre_box_ver_padding)
                    )
            ) {
                // Genre text
                Text(
                    text = genre.displayName,
                    fontSize = dimensionResource(R.dimen.first_screen_genre_text_fontSize).value.sp,
                    fontWeight = if (selected)
                        FontWeight.Bold else FontWeight.Normal,
                    fontFamily = FontFamily(Font(R.font.bruno_ace_sc)),
                    color = if (selected)
                        colorResource(R.color.md_theme_onPrimary)
                    else
                        colorResource(R.color.md_theme_onSecondaryContainer),
                    modifier = Modifier.align(Alignment.CenterStart)
                )

                // Plus / Check icon in bottom-right
                Icon(
                    painter = painterResource(
                        if (selected) R.drawable.check else R.drawable.plus
                    ),
                    contentDescription = if (selected) "Selected" else "Add",
                    tint = if (selected)
                        colorResource(R.color.md_theme_onPrimary)
                    else
                        colorResource(R.color.md_theme_onSecondaryContainer),
                    modifier = Modifier
                        .padding(bottom = dimensionResource(R.dimen.first_screen_genre_icon_bottom_padding))
                        .align(Alignment.BottomEnd)
                        .size(dimensionResource(R.dimen.first_screen_genre_icon_size))
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SomePreview() {
    GenreCard(
        genre = Genre.POP,
        selected = false,
        onClick = { },
        index = 1,
    )
}

