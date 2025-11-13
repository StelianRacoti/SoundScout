package ui.view

import android.animation.Animator
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.airbnb.lottie.LottieAnimationView
import infra.local.SharedPreferencesHelper
import com.example.songcatalogueapp.databinding.SplashScreenBinding
import core.repository.UserRepository
import core.usecase.CheckUserLoggedInUseCase
import infra.repository.UserRepositoryImpl
import ui.viewmodel.SplashViewModel
import ui.viewmodel.factory.SplashViewModelFactory
import util.navigateTo

class SplashScreenActivity : AppCompatActivity() {

    private var _binding: SplashScreenBinding? = null
    private val binding get() = _binding!!
    private lateinit var lottieAnimationView: LottieAnimationView
    private lateinit var sharedPref: SharedPreferencesHelper

    private lateinit var viewModel: SplashViewModel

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
        addAnimatorListeners()
        setObservers()
    }

    private fun setObservers() {
        viewModel.isLoggedIn.observe(this) { isLoggedIn ->
            navigateTo(if (isLoggedIn) MainActivity::class.java else AuthActivity::class.java)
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
                viewModel.checkUserLoggedIn()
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