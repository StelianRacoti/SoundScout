package com.example.songcatalogueapp

import android.animation.Animator
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.airbnb.lottie.LottieAnimationView
import com.example.demoapplication.util.SharedPreferencesHelper
import com.example.songcatalogueapp.databinding.SplashScreenBinding
import util.navigateTo

class SplashScreenActivity : AppCompatActivity() {

    private var _binding: SplashScreenBinding? = null
    private val binding get() = _binding!!
    private lateinit var lottieAnimationView: LottieAnimationView
    private lateinit var sharedPref: SharedPreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        sharedPref = SharedPreferencesHelper(this)
        super.onCreate(savedInstanceState)
        _binding = SplashScreenBinding.inflate(layoutInflater)
        val view = binding.root
        enableEdgeToEdge()
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        addAnimatorListeners()

    }

    private fun addAnimatorListeners() {

        lottieAnimationView.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationCancel(animation: Animator) {

            }

            override fun onAnimationEnd(animation: Animator) {
                val isLoggedIn = sharedPref.getBoolean(SharedPreferencesHelper.IS_LOGGED_IN)
                if (isLoggedIn) {
                    navigateTo(MainActivity::class.java)
                } else {
                    navigateTo(AuthActivity::class.java)
                }

            }

            override fun onAnimationRepeat(animation: Animator) {

            }

            override fun onAnimationStart(animation: Animator) {

            }

        })
    }

    private fun initViews() {

        lottieAnimationView = binding.lottieAnimation
    }

}