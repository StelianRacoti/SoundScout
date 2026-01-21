package com.example.songcatalogueapp.ui.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.songcatalogueapp.ui.OnboardingScreen
import com.example.songcatalogueapp.ui.viewmodel.OnboardingViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class OnboardingActivity : AppCompatActivity() {

    private val onboardingViewModel: OnboardingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            OnboardingScreen(
                onboardingViewModel = onboardingViewModel,
                onFinish = {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                })
        }
    }
}