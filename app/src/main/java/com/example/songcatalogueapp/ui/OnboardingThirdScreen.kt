package com.example.songcatalogueapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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

@Composable
fun ThirdScreen(onBack: () -> Unit, onFinish: () -> Unit) {

    var selectedArtists by remember { mutableStateOf(setOf<Int>()) }
    var checkedSignIn by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.md_theme_background))
    ) {
        Column {
            ScreenHeader(title = "", onBack)
            ScreenQuestion("Would you like to remember your sign in?")

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 20.dp)
            ) {
                Text(
                    text = "Remember me",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(start = 30.dp)
                )
                Switch(
                    checked = checkedSignIn,
                    onCheckedChange = { checkedSignIn = it },
                    modifier = Modifier.padding(start = 10.dp),
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = colorResource(R.color.md_theme_primary),
                        checkedTrackColor = colorResource(R.color.md_theme_primaryContainer),
                        uncheckedThumbColor = colorResource(R.color.md_theme_secondary),
                        uncheckedTrackColor = colorResource(R.color.md_theme_secondaryContainer)
                        
                    )
                )

            }
        }
        NextScreenElement(
            displayText = "Finish",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .clickable {
                    onFinish()
                }
        )
    }

}

@Preview
@Composable
fun Preview3() {
    ThirdScreen(onBack = {}, onFinish = {})
}