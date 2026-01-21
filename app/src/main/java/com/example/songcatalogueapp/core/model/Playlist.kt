package com.example.songcatalogueapp.core.model

import androidx.compose.ui.graphics.Color

data class Playlist(
    val id: Int = 0,
    val titleKey: PlaylistTitle,
    val songs: List<SongDetails> = emptyList(),
    val color: Color = Color.White
)

object PlaylistIDs {
    const val YOUR_SHELF = 1
    const val FAV_ARTISTS = 2
    const val FAV_GENRES = 3
    const val DISCOVER = 4
}

object PlaylistColor {
    val Pastels = listOf(
        Color(0xFFFFC1CC), // pastel pink
        Color(0xFFFFE5B4), // pastel orange
        Color(0xFFB0E0E6), // pastel blue
        Color(0xFFC1E1C1)  // pastel green
    )

    // Darker shades for text/icons
    val DarkShades = listOf(
        Color(0xFFC85A70), // darker pink
        Color(0xFFCC9A67), // darker orange
        Color(0xFF5B9ABF), // darker blue
        Color(0xFF6BA36B)  // darker green
    )

    // Helper function to get paired colors by index
    fun getBackground(index: Int): Color = Pastels.getOrElse(index) { Color.White }
    fun getTextColor(index: Int): Color = DarkShades.getOrElse(index) { Color.Black }
}