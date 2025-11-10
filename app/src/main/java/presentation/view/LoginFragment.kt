package presentation.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.demoapplication.util.SharedPreferencesHelper
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentLoginBinding
import util.navigateTo

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPref: SharedPreferencesHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        sharedPref = SharedPreferencesHelper(requireContext())
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        addTextChangedListeners()
        setClickListeners()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun checkCredentials(
    ): Boolean {

        val inputEmail = binding.loginTextEmail.text.toString()
        val inputPassword = binding.editTextPassword.text.toString()
        val savedEmail = sharedPref.getString(SharedPreferencesHelper.Companion.EMAIL)
        val savedPassword = sharedPref.getString(SharedPreferencesHelper.Companion.PASSWORD)

        if (inputEmail == savedEmail && inputPassword == savedPassword) {
            if (binding.loginSwitch.isChecked) {
                sharedPref.saveBoolean(SharedPreferencesHelper.Companion.IS_LOGGED_IN, true)
            }
            return true
        } else {
            return false
        }

    }

    private fun updateButtonState() {

        val emailNotEmpty = !binding.loginTextEmail.text.isNullOrEmpty()
        val passwordNotEmpty = !binding.editTextPassword.text.isNullOrEmpty()
        val shouldColor = emailNotEmpty && passwordNotEmpty

        binding.loginButton.isEnabled = shouldColor
    }

    private fun setClickListeners() {

        binding.loginButton.setOnClickListener {
            val credentialsOk = checkCredentials()

            if (credentialsOk) {
                navigateTo(MainActivity::class.java)
            } else {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.wrong_credentials_error),
                    Toast.LENGTH_SHORT
                ).show()
            }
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
}