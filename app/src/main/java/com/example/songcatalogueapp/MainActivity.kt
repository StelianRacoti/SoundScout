package com.example.songcatalogueapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.demoapplication.util.SharedPreferencesHelper
import com.example.songcatalogueapp.databinding.MainPageBinding
import util.navigateTo

class MainActivity : AppCompatActivity() {

    private var _binding: MainPageBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPrefs: SharedPreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        _binding = MainPageBinding.inflate(layoutInflater)
        sharedPrefs = SharedPreferencesHelper(this)
        enableEdgeToEdge()
        setContentView(binding.root)
        setOnClickListeners()
    }

    private fun setOnClickListeners() {

        binding.textLink.setOnClickListener {
            logout()
            navigateTo(AuthActivity::class.java)
        }
    }

    private fun logout() {
        sharedPrefs.saveBoolean(SharedPreferencesHelper.IS_LOGGED_IN, false)
    }
}
