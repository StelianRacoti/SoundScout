package com.example.songcatalogueapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.example.demoapplication.util.SharedPreferencesHelper
import com.google.android.material.button.MaterialButton
import org.intellij.lang.annotations.Pattern
import util.navigateTo

class RegisterActivity : AppCompatActivity() {
    private lateinit var registerButton: MaterialButton
    private lateinit var emailField: EditText
    private lateinit var passwordField: EditText
    private lateinit var confirmField: EditText
    private lateinit var nameSurnameField: EditText
    private lateinit var nicknameField: EditText
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.register_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        addChangedTextListeners()
        setOnClickListeners()
    }

    private fun setOnClickListeners() {

        registerButton.setOnClickListener {
            val email = emailField.text.toString()
            val password = passwordField.text.toString()
            saveCredentials(email, password)
            // Some debugging to check if they were saved properly
            Log.d("TAG VALUE", "Saved Email")
            Log.d("TAG VALUE", "Saved Password")
            navigateTo(LoginActivity::class.java)
        }
    }

    private fun addChangedTextListeners() {

        val fields = listOf(
            emailField, passwordField, confirmField,
            nameSurnameField, nicknameField
        )

        fields.forEach { field ->
            field.addTextChangedListener {
                updateRegisterButtonState()
            }
        }
    }

    private fun initViews() {

        registerButton = findViewById<MaterialButton>(R.id.register_button)
        registerButton.isEnabled = false
        emailField = findViewById<EditText>(R.id.edit_text_email)
        passwordField = findViewById<EditText>(R.id.edit_text_password)
        confirmField = findViewById<EditText>(R.id.edit_text_confirm_password)
        nameSurnameField = findViewById<EditText>(R.id.edit_text_name)
        nicknameField = findViewById<EditText>(R.id.edit_text_nickname)
    }

    private fun updateRegisterButtonState() {


        val emailValid = validateEmail(emailField.text.toString(), emailField)
        val passwordValid = validatePassword(passwordField.text.toString(), passwordField)
        val confirmPasswordValid = validateConfirmPassword(
            passwordField.text.toString(),
            confirmField.text.toString(),
            confirmField
        )

        val nameNotEmpty = nameSurnameField.text.toString().trim().isNotEmpty()
        val nicknameNotEmpty = nicknameField.text.toString().trim().isNotEmpty()

        registerButton.isEnabled = emailValid &&
                passwordValid &&
                confirmPasswordValid &&
                nameNotEmpty &&
                nicknameNotEmpty
    }

    private fun saveCredentials(email: String, password: String) {

        val sharedPref = SharedPreferencesHelper(this)
        sharedPref.saveString(SharedPreferencesHelper.EMAIL, email)
        sharedPref.saveString(SharedPreferencesHelper.PASSWORD, password)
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