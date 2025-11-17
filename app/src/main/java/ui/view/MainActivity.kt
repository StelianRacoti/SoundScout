package ui.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.songcatalogueapp.databinding.MainPageBinding
import core.usecase.SetUserLoggedOutUseCase
import infra.local.SharedPreferencesHelper
import infra.repository.UserRepositoryImpl
import ui.viewmodel.MainViewModel
import ui.viewmodel.factory.MainViewModelFactory
import util.navigateTo

class MainActivity : AppCompatActivity() {

    private var _binding: MainPageBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPrefs: SharedPreferencesHelper
    private lateinit var mainViewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        _binding = MainPageBinding.inflate(layoutInflater)

        setUpViewModel()
        enableEdgeToEdge()
        setOnClickListeners()
        setContentView(binding.root)
        setObservers()
    }

    private fun setObservers() {
        mainViewModel.setUserLoggedOut.observe(this) {
            navigateTo(AuthActivity::class.java)
        }
    }

    private fun setOnClickListeners() {
        binding.logoutButton.setOnClickListener {
            mainViewModel.setUserLoggedOut()
        }
    }

    private fun setUpViewModel() {
        sharedPrefs = SharedPreferencesHelper(this)
        val userRepository = UserRepositoryImpl(sharedPrefs)
        val userLoggedOutUseCase = SetUserLoggedOutUseCase(userRepository)
        val factory = MainViewModelFactory(userLoggedOutUseCase)
        mainViewModel = ViewModelProvider(this, factory).get(MainViewModel::class.java)

    }
}

