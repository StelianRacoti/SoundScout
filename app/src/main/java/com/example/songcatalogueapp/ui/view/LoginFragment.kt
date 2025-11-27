package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentLoginBinding
import com.example.songcatalogueapp.core.usecase.LoginUserUseCase
import com.example.songcatalogueapp.infra.local.SharedPreferencesHelper
import com.example.songcatalogueapp.infra.repository.UserRepositoryImpl
import com.example.songcatalogueapp.ui.viewmodel.LoginViewModel
import com.example.songcatalogueapp.ui.viewmodel.factory.LoginViewModelFactory
import com.example.songcatalogueapp.util.navigateTo
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPref: SharedPreferencesHelper

    private lateinit var loginViewModel: LoginViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        setUpViewModel()
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        initButton()
        addTextChangedListeners()
        setClickListeners()
        startCoroutines()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun initButton() {
        binding.loginButton.isEnabled = false
    }


    private fun updateButtonState() {

        loginViewModel.checkFields(
            binding.loginTextEmail.text.toString(),
            binding.editTextPassword.text.toString()
        )
    }

    private fun setClickListeners() {

        binding.loginButton.setOnClickListener {
            loginViewModel.loginUser(
                binding.loginTextEmail.text.toString(),
                binding.editTextPassword.text.toString(),
                binding.loginSwitch.isChecked
            )
        }
        binding.registerLink.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_register)
        }
    }

    private fun addTextChangedListeners() {

        // Update the button state everytime the text in the edit texts is changed
        binding.loginTextEmail.addTextChangedListener {
            updateButtonState()
        }

        binding.editTextPassword.addTextChangedListener {
            updateButtonState()
        }

    }

    private fun setUpViewModel() {
        sharedPref = SharedPreferencesHelper(requireContext())
        val userRepository = UserRepositoryImpl(sharedPref)
        val loginUserUseCase = LoginUserUseCase(userRepository)
        val factory = LoginViewModelFactory(loginUserUseCase)
        loginViewModel = ViewModelProvider(this, factory).get(LoginViewModel::class.java)
    }

    private fun startCoroutines() {

        lifecycleScope.launch {
            loginViewModel.loginUserState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { validCredentials ->
                if (validCredentials) {
                    navigateTo(MainActivity::class.java)
                } else {
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.wrong_credentials_error),
                        Toast.LENGTH_SHORT
                    ).show()

                }

            }
        }

        lifecycleScope.launch {
            loginViewModel.enableButtonState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { enableButtonState ->
                binding.loginButton.isEnabled = enableButtonState
            }
        }
    }
}