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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
    val cameraDeniedText = stringResource(R.string.profile_camera_permission_denied)


    //Permission launcher here
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            latestCameraUri?.let { uri ->
                cameraLauncher.launch(uri)  // ✅ only launch if non-null
            }
        } else {
            Toast.makeText(
                context,
                cameraDeniedText,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val savedUri = context.copyGalleryImageToApp(it)
            profilePageViewModel.onProfileImageSelected(savedUri)
        }

    }



    Column(Modifier.fillMaxSize()) {
        PageHeader(title = stringResource(R.string.profile_header_greeting, state.nickname))

        ProfileContent(
            uiState = state,
            onLogout = onLogout,
            onCameraClick = {
                // Create the URI BEFORE requesting permission
                val uri = createNewCameraUri(context)
                latestCameraUri = uri

                val permissionCheck = ContextCompat.checkSelfPermission(
                    context, Manifest.permission.CAMERA
                )
                if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                    cameraLauncher.launch(uri)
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
    uiState: ProfilePageState,
    onLogout: () -> Unit,
    onCameraClick: () -> Unit,
    onGalleryClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState) // ✅ enables scrolling
            .padding(dimensionResource(R.dimen.profile_screen_padding)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ProfilePicture(
            imageUri = uiState.profileImageUri,
            onCameraClick = onCameraClick,
            onGalleryClick = onGalleryClick
        )

        ProfileName(name = uiState.name)

        SectionTitle(stringResource(R.string.profile_section_favourite_genres))
        GenreChips(genres = uiState.favouriteGenres)

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.profile_large_spacing)))

        SectionTitle(stringResource(R.string.profile_section_favourite_artists))
        ArtistChips(uiState.favouriteArtists)

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.profile_large_spacing)))

        LogoutButton(onLogout = onLogout)
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = dimensionResource(R.dimen.profile_section_title_text_size).value.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily(Font(R.font.bruno_ace_sc)),
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(dimensionResource(R.dimen.profile_section_spacing)))
}

@Composable
fun GenreChips(genres: List<Genre>) {
    FlowRow(
        horizontalArrangement = Arrangement.Center,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.profile_artist_chip_vertical_padding))
    ) {
        genres.forEach { genre ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(colorResource(R.color.md_theme_primaryContainer))
                    .padding(
                        horizontal = dimensionResource(R.dimen.profile_chip_horizontal_padding),
                        vertical = dimensionResource(R.dimen.profile_chip_vertical_padding)
                    )
            ) {
                Text(
                    text = genre.displayName,
                    fontSize = dimensionResource(R.dimen.profile_chip_text_size).value.sp,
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
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.profile_artist_chip_vertical_padding))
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
            .padding(
                horizontal = dimensionResource(R.dimen.profile_artist_chip_horizontal_padding),
                vertical = dimensionResource(R.dimen.profile_artist_chip_vertical_padding)
            )
    ) {
        Text(
            text = artistName,
            fontSize = dimensionResource(R.dimen.profile_chip_text_size).value.sp,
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
            text = stringResource(R.string.profile_logout_button),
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
            .padding(dimensionResource(R.dimen.profile_picture_padding))
            .size(dimensionResource(R.dimen.profile_picture_size)),
        contentAlignment = Alignment.Center
    ) {

        Box(
            modifier = modifier
                .fillMaxSize()
                .clip(CircleShape)
                .border(
                    dimensionResource(R.dimen.profile_picture_border_width),
                    colorResource(R.color.md_theme_primary),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {

            val painter = rememberAsyncImagePainter(
                model = imageUri,
                placeholder = painterResource(R.drawable.profile_picture_placeholder),
                error = painterResource(R.drawable.profile_picture_placeholder)
            )

            Image(
                painter = painter,
                contentDescription = stringResource(R.string.profile_picture_content_desc),
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        // Edit button
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(dimensionResource(R.dimen.profile_edit_button_padding))
                .size(dimensionResource(R.dimen.profile_edit_button_size))
                .clip(CircleShape)
                .background(colorResource(R.color.md_theme_secondary_mediumContrast))
                .clickable { showPickerDialog = true },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.edit),
                contentDescription = stringResource(R.string.profile_edit_picture),
                tint = colorResource(R.color.md_theme_onSecondary_mediumContrast),
                modifier = Modifier.size(dimensionResource(R.dimen.profile_edit_icon_size))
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
        fontSize = dimensionResource(R.dimen.profile_name_text_size).value.sp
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
                .padding(
                    horizontal = dimensionResource(R.dimen.profile_bottom_sheet_horizontal_padding),
                    vertical = dimensionResource(R.dimen.profile_bottom_sheet_vertical_padding)
                ),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.profile_bottom_sheet_spacing))
        ) {

            Text(
                text = stringResource(R.string.profile_change_picture_title),
                style = MaterialTheme.typography.titleMedium,
                fontSize = dimensionResource(R.dimen.profile_bottom_sheet_title_text_size).value.sp
            )

            PickerOption(
                icon = painterResource(R.drawable.camera),
                text = stringResource(R.string.profile_take_photo),
                onClick = onCameraClick
            )

            PickerOption(
                icon = painterResource(R.drawable.gallery),
                text = stringResource(R.string.profile_choose_gallery),
                onClick = onGalleryClick
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.profile_screen_padding)))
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
            .padding(vertical = dimensionResource(R.dimen.profile_picker_row_vertical_padding)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(dimensionResource(R.dimen.profile_picker_icon_size)),
            tint = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.profile_screen_padding)))
        Text(text = text, fontSize = dimensionResource(R.dimen.profile_picker_option_text_size).value.sp)
    }

}
