package presentation.view

import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.demoapplication.util.SharedPreferencesHelper
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private lateinit var sharedPrefs: SharedPreferencesHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        sharedPrefs = SharedPreferencesHelper(requireContext())
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        addChangedTextListeners()
        setOnClickListeners()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setOnClickListeners() {

        binding.registerToLoginText.setOnClickListener {
            findNavController().navigate(R.id.action_register_to_login)
        }

        binding.registerButton.setOnClickListener {
            val email = binding.editTextEmail.text.toString()
            val password = binding.editTextPassword.text.toString()
            saveCredentials(email, password)
            // Some debugging to check if they were saved properly
            Log.d("TAG VALUE", "Saved Email")
            Log.d("TAG VALUE", "Saved Password")
            findNavController().navigate(R.id.action_register_to_login)
        }
    }

    private fun addChangedTextListeners() {

        val fields = listOf(
            binding.editTextEmail, binding.editTextPassword, binding.editTextConfirmPassword,
            binding.editTextName, binding.editTextNickname
        )

        fields.forEach { field ->
            field.addTextChangedListener {
                updateRegisterButtonState()
            }
        }
    }

    private fun updateRegisterButtonState() {


        val emailValid = validateEmail(binding.editTextEmail.text.toString(), binding.editTextEmail)
        val passwordValid =
            validatePassword(binding.editTextPassword.text.toString(), binding.editTextPassword)
        val confirmPasswordValid = validateConfirmPassword(
            binding.editTextPassword.text.toString(),
            binding.editTextConfirmPassword.text.toString(),
            binding.editTextConfirmPassword
        )

        val nameNotEmpty = binding.editTextName.text.toString().trim().isNotEmpty()
        val nicknameNotEmpty = binding.editTextNickname.text.toString().trim().isNotEmpty()

        binding.registerButton.isEnabled = emailValid &&
                passwordValid &&
                confirmPasswordValid &&
                nameNotEmpty &&
                nicknameNotEmpty
    }

    private fun saveCredentials(email: String, password: String) {

        val sharedPref = SharedPreferencesHelper(requireContext())
        sharedPref.saveString(SharedPreferencesHelper.Companion.EMAIL, email)
        sharedPref.saveString(SharedPreferencesHelper.Companion.PASSWORD, password)
    }

    private fun validateConfirmPassword(
        password: String,
        confirmedPassword: String,
        confirmText: EditText
    ): Boolean {

        if (password != confirmedPassword) {
            confirmText.error = getString(R.string.confirm_match_error)
            return false
        } else {
            confirmText.error = null
            return true
        }
    }

    private fun validateEmail(email: String, editText: EditText): Boolean {

        return when {
            email.isEmpty() -> {
                editText.error = null
                false
            }

            email.length < 4 -> {
                editText.error = getString(R.string.email_length_error)
                false
            }

            !email.matches(Regex("^[A-Za-z0-9@._-]+\$")) -> {
                editText.error = getString(R.string.email_characters_error)
                false
            }

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                editText.error = getString(R.string.email_format_error)
                false
            }

            else -> {
                editText.error = null
                true
            }
        }

    }

    private fun validatePassword(password: String, editText: EditText): Boolean {

        return when {
            password.isEmpty() -> {
                editText.error = null
                false
            }

            password.length < 8 -> {
                editText.error = getString(R.string.password_length_error)
                false
            }

            !password.matches(Regex(".*[A-Z].*")) -> {
                editText.error = getString(R.string.password_uppercase_error)
                false
            }

            !password.matches(Regex(".*[a-z].*")) -> {
                editText.error = getString(R.string.password_lowercase_error)
                false
            }

            !password.matches(Regex(".*\\d.*")) -> {
                editText.error = getString(R.string.password_digit_error)
                false
            }

            !password.matches(Regex(".*[!@#\$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) -> {
                editText.error = getString(R.string.password_special_error)
                false
            }

            else -> {
                editText.error = null
                true
            }
        }
    }
}