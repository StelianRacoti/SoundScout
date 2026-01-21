package com.example.songcatalogueapp.ui

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.ui.viewmodel.OnboardingViewModel


sealed class Screen(val route: String) {
    object Genres : Screen("genres")
    object Artists : Screen("artists")
}

@Composable
fun OnboardingScreen(
    onFinish: () -> Unit,
    onboardingViewModel: OnboardingViewModel
) {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Genres.route) {
        composable(Screen.Genres.route) {
            FirstScreen(
                onboardingViewModel = onboardingViewModel,
                onNext = { navController.navigate(Screen.Artists.route) },
                onBack = { (navController.context as? Activity)?.finish() })
        }
        composable(Screen.Artists.route) {
            SecondScreen(
                onboardingViewModel = onboardingViewModel,
                onNext = onFinish,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun BackArrowElement(onClick: () -> Unit) {
    Image(
        painter = painterResource(R.drawable.back_arrow),
        modifier = Modifier
            .size(size = dimensionResource(R.dimen.onboarding_back_arrow_size))
            .padding(dimensionResource(R.dimen.onboarding_back_arrow_padding))
            .clickable {
                onClick()
            },
        contentDescription = null
    )
}

@Composable
fun OnboardingPageTitle(title: String) {
    Text(
        text = title,
        color = colorResource(R.color.md_theme_onBackground),
        fontSize = dimensionResource(R.dimen.onboarding_title_fontSize).value.sp,
        //textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ScreenHeader(title: String, onArrowClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.onboarding_header_all_padding))
            .padding(top = dimensionResource(R.dimen.onboarding_header_top_padding)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BackArrowElement(onArrowClick)
        OnboardingPageTitle(title)
    }
}


@Composable
fun NextScreenElement(
    displayText: String,
    modifier: Modifier = Modifier,

    ) {
    Box(
        modifier = modifier
            .zIndex(1f) //ensures it stays on top
            .size(
                width = dimensionResource(R.dimen.onboarding_next_screen_button_width),
                height = dimensionResource(R.dimen.onboarding_next_screen_button_height)
            )
            .clip(RoundedCornerShape(dimensionResource(R.dimen.onboarding_next_screen_button_rounded_corner)))
            .background(colorResource(R.color.md_theme_primary_highContrast)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = displayText,
            fontSize = dimensionResource(R.dimen.onboarding_next_screen_button_fontSize).value.sp,
            color = colorResource(R.color.md_theme_onPrimary_highContrast),
            fontWeight = FontWeight.Bold
        )
    }
}


