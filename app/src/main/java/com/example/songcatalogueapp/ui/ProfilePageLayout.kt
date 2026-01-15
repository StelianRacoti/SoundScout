package com.example.songcatalogueapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.model.Genre
import com.example.songcatalogueapp.ui.viewmodel.ProfilePageViewModel

@Composable
fun ProfilePageScreen(
    profilePageViewModel: ProfilePageViewModel,
    onLogout: () -> Unit
) {

    val state by profilePageViewModel.state.collectAsStateWithLifecycle()

    ProfilePageScreen(uiState = state, onLogout = onLogout)

}

@Composable
fun ProfilePageScreen(
    uiState: ProfilePageState,
    onLogout: () -> Unit
) {

    Column(modifier = Modifier.fillMaxSize()) {

        PageHeader(title = "Hey, ${uiState.nickname}")

        ProfileContent(
            name = uiState.name,
            favouriteGenres = uiState.favouriteGenres,
            favouriteArtists = uiState.favouriteArtists,
            onLogout = onLogout
        )
    }


}


@Composable
fun ProfileContent(
    name: String,
    favouriteGenres: List<Genre>,
    favouriteArtists: List<ArtistDetails>,
    onLogout: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ProfilePicture()

        ProfileName(name = name)

        SectionTitle("Your favourite genres")
        GenreChips(genres = favouriteGenres)

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle("Your favourite artists")
        ArtistChips(favouriteArtists)

        Spacer(modifier = Modifier.weight(1f))

        LogoutButton(onLogout = onLogout)



    }


}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
    )
    Spacer(modifier = Modifier.height(12.dp))
}

@Composable
fun GenreChips(genres: List<Genre>) {
    FlowRow(
        horizontalArrangement = Arrangement.Center,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        genres.forEach { genre ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(colorResource(R.color.md_theme_primaryContainer))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = genre.displayName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun ArtistChips(
    artists: List<ArtistDetails>
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        artists.forEach { artist ->
            ArtistChip(artistName = artist.artistName)
        }
    }
}

@Composable
fun ArtistChip(
    artistName: String
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(colorResource(R.color.md_theme_primaryContainer))
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = artistName,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = colorResource(R.color.md_theme_onPrimaryContainer)
        )
    }
}

@Composable
fun LogoutButton(onLogout: () -> Unit) {
    Button(
        onClick = onLogout,
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorResource(R.color.md_theme_tertiaryContainer)
        )
    ) {
        Text(text = "Log out", color = colorResource(R.color.md_theme_onTertiaryContainer))
    }
}

@Composable
fun ProfilePicture(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(8.dp)
            .size(140.dp)
            .clip(CircleShape)
            .background(colorResource(R.color.md_theme_primaryContainer))
            ,
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.profile_picture_placeholder),
            contentDescription = "Profile picture",
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun ProfileName(name: String) {

    Text(
        text = name,
        fontSize = 24.sp
    )
    Spacer(modifier = Modifier.height(12.dp))
}

@Preview(showBackground = true)
@Composable
fun ProfilePagePreview() {
    ProfilePageScreen(
        uiState = ProfilePageState(
            nickname = "Stelian",
            favouriteGenres = listOf(
                Genre.POP,
                Genre.ROCK,
                Genre.JAZZ,
                Genre.POP,
                Genre.ROCK,
                Genre.JAZZ,
                Genre.POP,
                Genre.ROCK,
                Genre.JAZZ

            ),
            favouriteArtists = listOf(
                ArtistDetails(id = 1, artistName = "Daft Punk"),
                ArtistDetails(id = 2, artistName = "Arctic Monkeys"),
                ArtistDetails(id = 3, artistName = "Radiohead"),
                ArtistDetails(id = 1, artistName = "Dua Lipa"),
                ArtistDetails(id = 2, artistName = "Eagles"),
                ArtistDetails(id = 3, artistName = "Queen")
            )
        ),
        onLogout = {}
    )
}