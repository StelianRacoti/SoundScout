package com.example.songcatalogueapp.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.Genre


@Composable
private fun GenreSelection(
    genres: List<Genre>,
    selectedGenres: Set<Genre>,
    onSelectionChanged: (Set<Genre>) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        FlowRow(
            modifier = Modifier.padding(top = 30.dp)
        ) {
            genres.forEach { genre ->
                GenreChip(
                    genre = genre,
                    selected = selectedGenres.contains(genre),
                    onClick = {
                        val updatedSelection =
                            if (selectedGenres.contains(genre))
                                selectedGenres - genre
                            else
                                selectedGenres + genre

                        onSelectionChanged(updatedSelection)
                    }
                )
            }
        }
    }
}


@Composable
private fun GenreChip(
    genre: Genre,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        modifier = Modifier.padding(horizontal = 6.dp),
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = genre.displayName,
                fontSize = 26.sp
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = colorResource(R.color.md_theme_primaryContainer),
            selectedContainerColor = colorResource(R.color.md_theme_primary),
            labelColor = colorResource(R.color.md_theme_onPrimaryContainer),
            selectedLabelColor = colorResource(R.color.md_theme_onPrimary)
        )

    )
}


@Composable
fun FirstScreen(
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    var selectedGenres by remember { mutableStateOf(setOf<Genre>()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.md_theme_background))
    ) {
        Column(
            modifier = Modifier.padding(bottom = 80.dp)
        ) {
            ScreenHeader(onBack)
            ScreenQuestion("What genres of music do you listen to?")

            GenreSelection(
                genres = Genre.entries,
                selectedGenres = selectedGenres,
                onSelectionChanged = { newSelection ->
                    selectedGenres = newSelection
                    Log.d("Onboarding", "Selected genres: ${newSelection.map { it.displayName }}")
                }
            )
        }

        NextScreenElement(
            displayText = "Next >",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .clickable(enabled = selectedGenres.isNotEmpty()) {
                    Log.d(
                        "Onboarding",
                        "Final selected genres: ${selectedGenres.map { it.displayName }}"
                    )
                    onNext()
                }
        )
    }
}

@Preview
@Composable
fun Preview2() {
    FirstScreen(onNext = {}, onBack = {})
}
