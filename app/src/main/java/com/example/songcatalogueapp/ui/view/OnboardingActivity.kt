package com.example.songcatalogueapp.ui.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.songcatalogueapp.ui.OnboardingScreen

class OnboardingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            OnboardingScreen(modifier = Modifier.fillMaxSize()) {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
}