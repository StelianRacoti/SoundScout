package com.example.songcatalogueapp.ui

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.songcatalogueapp.R


sealed class Screen(val route: String) {
    object Genres : Screen("genres")
    object Artists : Screen("artists")
}

@Composable
fun OnboardingScreen(modifier: Modifier, onFinish: () -> Unit) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Genres.route) {
        composable(Screen.Genres.route) {
            FirstScreen(onNext = {
                navController.navigate(Screen.Artists.route)
            }, onBack = { (navController.context as? Activity)?.finish() })
        }
        composable(Screen.Artists.route) {
            SecondScreen(
                onBack = { navController.popBackStack() },
                onFinish = onFinish
            )
        }
    }
}

@Composable
fun BackArrowElement(onClick: () -> Unit) {
    Image(
        painter = painterResource(R.drawable.back_arrow),
        modifier = Modifier
            .size(size = 50.dp)
            .padding(10.dp)
            .clickable {
                onClick()
            },
        contentDescription = null
    )
}

@Composable
fun OnboardingPageTitle() {
    Text(
        text = "Personalize your account",
        color = colorResource(R.color.md_theme_onBackground),
        fontSize = 20.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ScreenHeader(onArrowClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .padding(top = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BackArrowElement(onArrowClick)
        OnboardingPageTitle()
    }
}

@Composable
fun SearchArtistBar(
    placeholderText: String = "Search artists...",
    onSearchTextChanged: (String) -> Unit
) {
    var searchText by remember { mutableStateOf("") }

    OutlinedTextField(
        value = searchText,
        onValueChange = {
            searchText = it
            onSearchTextChanged(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        placeholder = { Text(text = placeholderText) },
        singleLine = true,
        shape = MaterialTheme.shapes.medium
    )
}

@Composable
fun ScreenQuestion(question: String) {

    Text(
        text = question,
        modifier = Modifier.padding(top = 30.dp, start = 15.dp, end = 15.dp),
        fontSize = 34.sp,
        lineHeight = 40.sp
    )

}




@Composable
fun NextScreenElement(
    displayText: String,
    modifier: Modifier = Modifier,

    ) {
    Box(
        modifier = modifier
            .zIndex(1f) //ensures it stays on top
            .size(width = 100.dp, height = 50.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(colorResource(R.color.md_theme_primary_highContrast)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = displayText,
            fontSize = 20.sp,
            color = colorResource(R.color.md_theme_onPrimary_highContrast),
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview
@Composable
fun Preview() {
    SecondScreen(
        onBack = {},
        onFinish = {}
    )
}

