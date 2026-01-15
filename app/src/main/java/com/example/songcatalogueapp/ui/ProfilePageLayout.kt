package com.example.songcatalogueapp.ui

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.rememberAsyncImagePainter
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.ArtistDetails
import com.example.songcatalogueapp.core.model.Genre
import com.example.songcatalogueapp.ui.viewmodel.ProfilePageViewModel
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProfilePageScreen(
    profilePageViewModel: ProfilePageViewModel,
    onLogout: () -> Unit
) {
    val context = LocalContext.current

    val state by profilePageViewModel.state.collectAsStateWithLifecycle()

    // Keep track of the latest URI for the camera
    var latestCameraUri by remember { mutableStateOf<Uri?>(null) }
    latestCameraUri = state.profileImageUri

// Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            // latestCameraUri is guaranteed to be non-null here
            latestCameraUri?.let { uri ->
                profilePageViewModel.onProfileImageSelected(uri)
            }
        }
    }

    //Permission launcher here
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            latestCameraUri?.let { uri ->
                cameraLauncher.launch(uri)  // ✅ only launch if non-null
            }
        } else {
            Toast.makeText(context, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val savedUri = context.copyGalleryImageToApp(it)
            profilePageViewModel.onProfileImageSelected(savedUri) }

    }



    Column(Modifier.fillMaxSize()) {
        PageHeader(title = "Hey, ${state.nickname}")

        ProfileContent(
            uiState = state,
            onLogout = onLogout,
            onCameraClick = {
                val permissionCheck = ContextCompat.checkSelfPermission(
                    context, Manifest.permission.CAMERA
                )
                if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                    val uri = createNewCameraUri(context)
                    latestCameraUri = uri
                    cameraLauncher.launch(uri) // ✅ now 'uri' is non-null
                } else {
                    permissionLauncher.launch(Manifest.permission.CAMERA)
                }
            },
            onGalleryClick = {
                galleryLauncher.launch("image/*")
            }
        )
    }
}


@Composable
fun ProfileContent(
    uiState: ProfilePageState,        // Pass the full UI state
    onLogout: () -> Unit,
    onCameraClick: () -> Unit,       // Callback to launch camera
    onGalleryClick: () -> Unit       // Callback to launch gallery
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        // Pass the ViewModel-controlled image URI
        ProfilePicture(
            imageUri = uiState.profileImageUri,
            onCameraClick = onCameraClick,
            onGalleryClick = onGalleryClick
        )

        ProfileName(name = uiState.name)

        SectionTitle("Your favourite genres")
        GenreChips(genres = uiState.favouriteGenres)

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle("Your favourite artists")
        ArtistChips(uiState.favouriteArtists)

        Spacer(modifier = Modifier.weight(1f))

        LogoutButton(onLogout = onLogout)
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily(Font(R.font.bruno_ace_sc))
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
            containerColor = colorResource(R.color.md_theme_primaryContainer_mediumContrast)
        )
    ) {
        Text(
            text = "Log out",
            color = colorResource(R.color.md_theme_onPrimaryContainer_mediumContrast)
        )
    }
}

@Composable
fun ProfilePicture(
    modifier: Modifier = Modifier,
    imageUri: Uri? = null,
    onCameraClick: () -> Unit,
    onGalleryClick: () -> Unit
) {
    var showPickerDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .padding(8.dp)
            .size(140.dp),
        contentAlignment = Alignment.Center
    ) {

        // Profile image
        Box(
            modifier = modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(colorResource(R.color.md_theme_primaryContainer))
                .border(3.dp, colorResource(R.color.md_theme_primary), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            if (imageUri != null) {
                Image(
                    painter = rememberAsyncImagePainter(model = imageUri),
                    contentDescription = "Profile picture",
                    modifier = Modifier
                        .fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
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

        // Edit button
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
                .size(36.dp)
                .clip(CircleShape)
                .background(colorResource(R.color.md_theme_secondary_mediumContrast))
                .clickable { showPickerDialog = true },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.edit),
                contentDescription = "Edit profile picture",
                tint = colorResource(R.color.md_theme_onSecondary_mediumContrast),
                modifier = Modifier.size(18.dp)
            )
        }
    }

    if (showPickerDialog) {
        ProfileImagePickerBottomSheet(
            onDismiss = { showPickerDialog = false },
            onCameraClick = {
                showPickerDialog = false
                onCameraClick()
            },
            onGalleryClick = {
                showPickerDialog = false
                onGalleryClick()
            }
        )
    }
}

private fun Context.createImageFile(): File {
    val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.UK).format(Date())
    val fileName = "JPEG_${timestamp}_"

    val storageDir: File? = getExternalFilesDir(Environment.DIRECTORY_PICTURES)

    return File.createTempFile(
        fileName,  // prefix
        ".jpg",    // suffix
        storageDir // directory
    )
}

fun createNewCameraUri(context: Context): Uri {
    val file = context.createImageFile() // new file
    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        file
    )
}

fun Context.copyGalleryImageToApp(uri: Uri): Uri {
    val inputStream = contentResolver.openInputStream(uri) ?: return uri
    val file = createImageFile() // same function you already use
    file.outputStream().use { output ->
        inputStream.copyTo(output)
    }
    return FileProvider.getUriForFile(this, "$packageName.provider", file)
}

@Composable
fun ProfileName(name: String) {

    Text(
        text = name,
        fontSize = 24.sp
    )
    Spacer(modifier = Modifier.height(12.dp))
}

// For the photo picker pop up
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileImagePickerBottomSheet(
    onDismiss: () -> Unit,
    onCameraClick: () -> Unit,
    onGalleryClick: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        dragHandle = { ModalBottomSheetDefaults },
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Text(
                text = "Change profile picture",
                style = MaterialTheme.typography.titleMedium,
                fontSize = 24.sp
            )

            PickerOption(
                icon = painterResource(R.drawable.camera),
                text = "Take photo",
                onClick = onCameraClick
            )

            PickerOption(
                icon = painterResource(R.drawable.gallery),
                text = "Choose from gallery",
                onClick = onGalleryClick
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PickerOption(
    icon: Painter,
    text: String,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(32.dp),
            tint = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text, fontSize = 20.sp)
    }

}

//@Preview(showBackground = true)
//@Composable
//fun ProfilePagePreview() {
//    ProfilePageScreen(
//        uiState = ProfilePageState(
//            nickname = "Stelian",
//            favouriteGenres = listOf(
//                Genre.POP,
//                Genre.ROCK,
//                Genre.JAZZ,
//                Genre.POP,
//                Genre.ROCK,
//                Genre.JAZZ,
//                Genre.POP,
//                Genre.ROCK,
//                Genre.JAZZ
//
//            ),
//            favouriteArtists = listOf(
//                ArtistDetails(id = 1, artistName = "Daft Punk"),
//                ArtistDetails(id = 2, artistName = "Arctic Monkeys"),
//                ArtistDetails(id = 3, artistName = "Radiohead"),
//                ArtistDetails(id = 1, artistName = "Dua Lipa"),
//                ArtistDetails(id = 2, artistName = "Eagles"),
//                ArtistDetails(id = 3, artistName = "Queen")
//            )
//        ),
//        onLogout = {}
//    )
//}