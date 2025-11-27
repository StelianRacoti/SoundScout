package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.usecase.RegisterUserUseCase
import com.example.songcatalogueapp.databinding.FragmentRegisterBinding
import com.example.songcatalogueapp.infra.local.SharedPreferencesHelper
import com.example.songcatalogueapp.infra.repository.UserRepositoryImpl
import com.example.songcatalogueapp.ui.viewmodel.RegisterViewModel
import com.example.songcatalogueapp.ui.viewmodel.factory.RegisterViewModelFactory
import com.example.songcatalogueapp.util.AuthError
import com.example.songcatalogueapp.util.AuthStatus
import kotlinx.coroutines.launch

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPrefs: SharedPreferencesHelper
    private lateinit var registerViewModel: RegisterViewModel

    private var _correctRegistration: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        setUpViewModel()
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        setOnClickListeners()
        startCoroutines()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun startCoroutines() {
        lifecycleScope.launch {
            registerViewModel.validCredentials.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { authStatus ->
                when (authStatus) {

                    is AuthStatus.AuthSuccess -> {
                        _correctRegistration = true
                    }

                    is AuthStatus.AuthError -> mapErrors(authStatus)
                }
            }
        }

    }

    private fun mapErrors(authStatus: AuthStatus.AuthError) {
        when (authStatus.error) {
            AuthError.INVALID_NAME -> binding.editTextName.error =
                getString(R.string.name_surname_error)

            AuthError.INVALID_NICKNAME -> binding.editTextNickname.error =
                getString(R.string.nickname_error)

            AuthError.INVALID_EMAIL -> binding.editTextEmail.error =
                getString(R.string.email_format_error)

            AuthError.INVALID_PASSWORD -> binding.editTextPassword.error =
                getString(R.string.password_error)

            AuthError.MISMATCHED_PASSWORDS -> binding.editTextConfirmPassword.error =
                getString(R.string.confirm_match_error)

            else -> binding.editTextEmail.error =
                getString(R.string.wrong_credentials_error)
        }
    }

    private fun setUpViewModel() {
        sharedPrefs = SharedPreferencesHelper(requireContext())
        val userRepository = UserRepositoryImpl(sharedPrefs)
        val userRegisterUserUseCase = RegisterUserUseCase(userRepository)
        val factory = RegisterViewModelFactory(userRegisterUserUseCase)
        registerViewModel = ViewModelProvider(this, factory).get(RegisterViewModel::class.java)
    }

    private fun setOnClickListeners() {

        binding.registerToLoginText.setOnClickListener {
            findNavController().navigate(R.id.action_register_to_login)
        }

        binding.registerButton.setOnClickListener {
            registerViewModel.validateFields(
                binding.editTextName.text.toString(),
                binding.editTextNickname.text.toString(),
                binding.editTextEmail.text.toString(),
                binding.editTextPassword.text.toString(),
                binding.editTextConfirmPassword.text.toString()
            )
            if (_correctRegistration) {
                findNavController().navigate(R.id.action_register_to_login)
            }
        }
    }
}