package com.example.songcatalogueapp

import android.animation.Animator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.text.input.TransformedText
import com.airbnb.lottie.LottieAnimationView
import com.example.demoapplication.util.SharedPreferencesHelper
import util.navigateTo

class MainActivity : AppCompatActivity() {

    private lateinit var loginText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main_page)
        initViews()
        setOnClickListeners()
    }

    private fun initViews() {

        loginText = findViewById<TextView>(R.id.text_link)
    }

    private fun setOnClickListeners() {

        loginText.setOnClickListener {
            logout()
            navigateTo(LoginActivity::class.java)
        }
    }

    private fun logout() {
        val sharedPrefs = SharedPreferencesHelper(this)
        sharedPrefs.saveBoolean(SharedPreferencesHelper.IS_LOGGED_IN, false)
    }
}
