package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentRegisterBinding
import com.example.songcatalogueapp.ui.viewmodel.RegisterViewModel
import com.example.songcatalogueapp.util.AuthError
import com.example.songcatalogueapp.util.AuthStatus
import com.example.songcatalogueapp.util.navigateTo
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private val registerViewModel: RegisterViewModel by viewModels()

    private var _correctRegistration: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        //using insets so that the keyboard doesn't cover up the edit box

        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())
            v.setPadding(0, 0, 0, imeInsets.bottom)
            insets
        }

        setOnClickListeners()
        setFocusListeners()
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

    private fun setOnClickListeners() {

        binding.registerToLoginText.setOnClickListener {
            findNavController().navigateUp()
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
                navigateTo(OnboardingActivity::class.java)
                requireActivity().finish()
            }
        }
    }

    private fun setFocusListeners() {

        with(binding) {
            editTextName.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) scrollToView(v)
            }
            editTextNickname.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) scrollToView(v)
            }
            editTextEmail.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) scrollToView(v)
            }
            editTextPassword.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) scrollToView(v)
            }
            editTextConfirmPassword.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) scrollToView(v)
            }
        }

    }

    //helper method to scroll to the edit box in focus
    private fun scrollToView(view: View) {
        binding.fragmentRegister.post {
            binding.fragmentRegister.smoothScrollTo(0, view.top)
        }
    }
}
