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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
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
    object SignIn : Screen("signin")
}

@Composable
fun OnboardingScreen(
    modifier: Modifier,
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
            .size(size = 50.dp)
            .padding(10.dp)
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
        fontSize = 20.sp,
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ScreenHeader(title: String, onArrowClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .padding(top = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BackArrowElement(onArrowClick)
        OnboardingPageTitle(title)
    }
}


@Composable
fun ScreenQuestion(question: String) {

    Text(
        text = question,
        modifier = Modifier.padding(all = 15.dp),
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

//@Preview
//@Composable
//fun Preview() {
//    SecondScreen(
//        onBack = {},
//        onNext = {}
//    )
//}

