package com.example.songcatalogueapp.ui.view

import android.animation.Animator
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.airbnb.lottie.LottieAnimationView
import com.example.songcatalogueapp.databinding.SplashScreenBinding
import com.example.songcatalogueapp.ui.viewmodel.SplashViewModel
import com.example.songcatalogueapp.util.navigateTo
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashScreenActivity : AppCompatActivity() {

    private var _binding: SplashScreenBinding? = null
    private val binding get() = _binding!!
    private lateinit var lottieAnimationView: LottieAnimationView
    private val viewModel: SplashViewModel by viewModels()

    private var _isLoggedIn: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {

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
        startCoroutines()
        addAnimatorListeners()
    }

    private fun startCoroutines() {

        lifecycleScope.launch {
            viewModel.loggedInState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { isLoggedIn ->
                _isLoggedIn = isLoggedIn
            }
        }
    }

    private fun addAnimatorListeners() {

        lottieAnimationView.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationCancel(animation: Animator) {

            }

            override fun onAnimationEnd(animation: Animator) {
                navigateTo(if (_isLoggedIn) MainActivity::class.java else AuthActivity::class.java)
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