package com.example.songcatalogueapp

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.example.demoapplication.util.SharedPreferencesHelper
import com.google.android.material.button.MaterialButton
import util.navigateTo

class LoginActivity : AppCompatActivity() {

    private lateinit var loginButton: MaterialButton
    private lateinit var registerText: TextView
    private lateinit var emailField: EditText
    private lateinit var passwordField: EditText
    private lateinit var rememberSwitch: SwitchCompat
    private lateinit var sharedPref: SharedPreferencesHelper
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        addTextChangedListeners()
        setClickListeners()
    }

    private fun checkCredentials(
    ): Boolean {

        val inputEmail = emailField.text.toString()
        val inputPassword = passwordField.text.toString()
        val savedEmail = sharedPref.getString(SharedPreferencesHelper.EMAIL)
        val savedPassword = sharedPref.getString(SharedPreferencesHelper.PASSWORD)

        if (inputEmail == savedEmail && inputPassword == savedPassword) {
            if (rememberSwitch.isChecked) {
                sharedPref.saveBoolean(SharedPreferencesHelper.IS_LOGGED_IN, true)
            }
            return true
        } else {
            return false
        }

    }

    private fun updateButtonState() {

        val emailNotEmpty = !emailField.text.isNullOrEmpty()
        val passwordNotEmpty = !passwordField.text.isNullOrEmpty()
        val shouldColor = emailNotEmpty && passwordNotEmpty

        loginButton.isEnabled = shouldColor
    }

    private fun setClickListeners() {

        loginButton.setOnClickListener {
            val credentialsOk = checkCredentials()

            if (credentialsOk) {
                navigateTo(MainActivity::class.java)
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.wrong_credentials_error),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        registerText.setOnClickListener {
            navigateTo(RegisterActivity::class.java)
        }
    }

    private fun initViews() {

        sharedPref = SharedPreferencesHelper(this)
        loginButton = findViewById<MaterialButton>(R.id.login_button)
        // Start with button disabled
        loginButton.isEnabled = false
        registerText = findViewById<TextView>(R.id.register_link)
        emailField = findViewById<EditText>(R.id.login_text_email)
        passwordField = findViewById<EditText>(R.id.edit_text_password)
        rememberSwitch = findViewById<SwitchCompat>(R.id.login_switch)
    }

    private fun addTextChangedListeners() {

        // Update the button state everytime the text in the edit texts is changed
        emailField.addTextChangedListener {
            updateButtonState()
        }
        passwordField.addTextChangedListener {
            updateButtonState()
        }


    }
}