package com.example.songcatalogueapp.ui.view

import android.animation.Animator
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.airbnb.lottie.LottieAnimationView
import com.example.songcatalogueapp.core.usecase.CheckUserLoggedInUseCase
import com.example.songcatalogueapp.databinding.SplashScreenBinding
import com.example.songcatalogueapp.infra.local.SharedPreferencesHelper
import com.example.songcatalogueapp.infra.repository.UserRepositoryImpl
import com.example.songcatalogueapp.ui.viewmodel.SplashViewModel
import com.example.songcatalogueapp.ui.viewmodel.factory.SplashViewModelFactory
import com.example.songcatalogueapp.util.navigateTo
import kotlinx.coroutines.launch

class SplashScreenActivity : AppCompatActivity() {

    private var _binding: SplashScreenBinding? = null
    private val binding get() = _binding!!
    private lateinit var lottieAnimationView: LottieAnimationView
    private lateinit var sharedPref: SharedPreferencesHelper
    private lateinit var viewModel: SplashViewModel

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

        setUpViewModel()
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

    private fun setUpViewModel() {

        sharedPref = SharedPreferencesHelper(this)
        val userRepository = UserRepositoryImpl(sharedPref)
        val checkUserLoggedInUseCase = CheckUserLoggedInUseCase(userRepository)
        val factory = SplashViewModelFactory(checkUserLoggedInUseCase)
        viewModel = ViewModelProvider(this, factory).get(SplashViewModel::class.java)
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